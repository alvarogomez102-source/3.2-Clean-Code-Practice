import sys


class ConsoleConfirmationSender:
    def __init__(self, output=None):
        self.output = output or sys.stdout

    def send(self, booking, total) -> None:
        print(
            f"EMAIL to {booking.guest_email}: "
            f"Booking {booking.reference} confirmed for EUR {total:.2f}",
            file=self.output,
        )
