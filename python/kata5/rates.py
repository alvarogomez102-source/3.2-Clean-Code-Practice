from types import MappingProxyType
from dataclasses import dataclass

TICKET_RATES = MappingProxyType({
    "standard": 120,
    "student": 80,
    "sponsor": 250
})

DAYS_UNTIL_EVENT_DISCOUNT_TIME = 30
DAYS_UNTIL_EVENT_DISCOUNT = 0.85
GROUP_SIZE_DISCOUNT = 0.9
MEAL_RATE = 20.0
TAX_RATE = 1.07
SERVICE_PRICE = 5.0


@dataclass(frozen=True)
class TicketRates:
    def base_for(self, ticket_type: str) -> int:
        if ticket_type in TICKET_RATES:
            return TICKET_RATES[ticket_type]
        raise ValueError("Unknown ticket type")
