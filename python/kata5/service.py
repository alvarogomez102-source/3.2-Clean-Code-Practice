from dataclasses import dataclass
from delivery import EmailConfirmationSender
from rates import (
    DAYS_UNTIL_EVENT_DISCOUNT,
    DAYS_UNTIL_EVENT_DISCOUNT_TIME,
    GROUP_SIZE_DISCOUNT,
    MEAL_RATE,
    SERVICE_PRICE,
    TAX_RATE,
    TicketRates,
)
from storage import CsvRegistrationStore
from dashboard import RegistrationDashboard, DashboardData
from models import Attendee, Conference


@dataclass(frozen=True)
class Quote:
    attendee: Attendee
    total: float


class QuoteCalculator:
    def __init__(self, rates: TicketRates | None = None):
        self.rates = rates or TicketRates()

    def calculate(self, conference: Conference, attendee: Attendee) -> Quote:
        base = self.rates.base_for(attendee.ticket_type)
        subtotal = base * attendee.group_size
        if conference.days_until_event >= DAYS_UNTIL_EVENT_DISCOUNT_TIME:
            subtotal *= DAYS_UNTIL_EVENT_DISCOUNT
        if attendee.group_size >= 3:
            subtotal *= GROUP_SIZE_DISCOUNT
        if attendee.wants_meal:
            subtotal += MEAL_RATE * attendee.group_size
        total = round((subtotal + SERVICE_PRICE) * TAX_RATE, 2)
        return Quote(attendee=attendee, total=total)


class AuditLogger:
    def __init__(self):
        self.audit: list[str] = []

    def log_quote(self, attendee: Attendee, total: float) -> None:
        self.audit.append(f"QUOTED {attendee.email} EUR {total:.2f}")

    def get_audit(self) -> list[str]:
        return self.audit.copy()


class RegistrationProcessor:
    def __init__(
        self,
        store: CsvRegistrationStore | None = None,
        sender: EmailConfirmationSender | None = None,
    ):
        self.store = store or CsvRegistrationStore()
        self.sender = sender or EmailConfirmationSender()

    def process(self, conference: Conference, quote: Quote) -> float:
        self.store.save(conference, quote.attendee, quote.total)
        self.sender.send(quote.attendee, quote.total)
        return quote.total


class RegistrationService:
    def __init__(
        self,
        conference: Conference,
        calculator: QuoteCalculator | None = None,
        processor: RegistrationProcessor | None = None,
        logger: AuditLogger | None = None,
        dashboard: RegistrationDashboard | None = None,
    ):
        self.conference = conference
        self.calculator = calculator or QuoteCalculator()
        self.processor = processor or RegistrationProcessor()
        self.logger = logger or AuditLogger()
        self.dashboard = dashboard or RegistrationDashboard()
        self.receipts: list[Quote] = []

    def quote(self, attendee: Attendee) -> Quote:
        quote = self.calculator.calculate(self.conference, attendee)
        self.logger.log_quote(quote.attendee, quote.total)
        return quote

    def register(self, quote: Quote) -> float:
        amount = self.processor.process(self.conference, quote)
        self.receipts.append(quote)
        return amount

    def get_dashboard(self) -> DashboardData:
        return self.dashboard.build(self.conference, self.receipts, self.logger.get_audit())
