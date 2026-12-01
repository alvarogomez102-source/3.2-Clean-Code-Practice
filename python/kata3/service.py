from dataclasses import dataclass
from delivery import ConsoleConfirmationSender
from rates import BREAKFAST_RATE, RoomRateTable
from storage import CsvBookingStore
from validation import BookingValidator


@dataclass
class BookingServiceConfig:
    validator: BookingValidator
    rates: RoomRateTable
    store: CsvBookingStore
    sender: ConsoleConfirmationSender


class BookingService:
    def __init__(self, config: BookingServiceConfig | None = None):
        if config is None:
            config = BookingServiceConfig(
                validator=BookingValidator(),
                rates=RoomRateTable(),
                store=CsvBookingStore(),
                sender=ConsoleConfirmationSender(),
            )
        self.validator = config.validator
        self.rates = config.rates
        self.store = config.store
        self.sender = config.sender

    def confirm(self, booking) -> float:
            result = self.validator.validate(booking)
            if not result.is_valid:
                raise ValueError("; ".join(result.errors))
            total = self.calc_total(booking)
            self.store.save(booking, total)
            self.sender.send(booking, total)
            return total

    def calc_total(self, booking) -> float:
        total = self.rates.rate_for(booking.room_type) * booking.nights
        if booking.breakfast:
            total += booking.nights * BREAKFAST_RATE
        return total
