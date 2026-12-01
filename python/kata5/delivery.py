import sys


class EmailConfirmationSender:
    def __init__(self, output=None):
        self.output = output or sys.stdout

    def send(self, attendee, amount) -> None:
        print(
            f"EMAIL to {attendee.email}: registration confirmed, EUR {amount:.2f}",
            file=self.output,
        )
