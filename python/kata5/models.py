from dataclasses import dataclass
import re

EMAIL_PATTERN = re.compile(r"^[^@]+@[^@]+\.[^@]+$")


@dataclass(frozen=True)
class Attendee:
    name: str
    email: str
    ticket_type: str
    group_size: int
    wants_meal: bool

    def __post_init__(self):
        if not self.name:
            raise ValueError("Name is required")
        if not EMAIL_PATTERN.match(self.email):
            raise ValueError("A valid email is required")
        if self.group_size < 1:
            raise ValueError("Group size must be positive")


@dataclass(frozen=True)
class Conference:
    code: str
    title: str
    days_until_event: int

    def __post_init__(self):
        if not self.code:
            raise ValueError("Conference code is required")
        if self.days_until_event < 0:
            raise ValueError("Days until event cannot be negative")
