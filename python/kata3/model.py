from dataclasses import dataclass
import re


EMAIL_PATTERN = re.compile(r"^[^@]+@[^@]+\.[^@]+$")


@dataclass(frozen=True)
class Booking:
    reference: str
    guest_name: str
    guest_email: str
    room_type: str
    nights: int
    breakfast: bool

    def __post_init__(self):
        if not self.reference:
            raise ValueError("Reference is required")
        if self.nights < 1:
            raise ValueError("Nights must be positive")
        if not EMAIL_PATTERN.match(self.guest_email):
            raise ValueError("A valid guest email is required")
