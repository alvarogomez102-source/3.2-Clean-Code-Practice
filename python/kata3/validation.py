from dataclasses import dataclass
import re


EMAIL_PATTERN = re.compile(r"^[^@]+@[^@]+\.[^@]+$")


@dataclass(frozen=True)
class ValidationResult:
    is_valid: bool
    errors: tuple[str, ...]

    @classmethod
    def success(cls):
        return cls(is_valid=True, errors=())

    @classmethod
    def failure(cls, *errors: str):
        return cls(is_valid=False, errors=errors)


class BookingValidator:
    def validate(self, booking) -> ValidationResult:
        errors = []
        if not booking.reference or booking.nights < 1:
            errors.append("Reference and a positive stay are required")
        if not EMAIL_PATTERN.match(booking.guest_email):
            errors.append("A valid guest email is required")
        if errors:
            return ValidationResult.failure(*errors)
        return ValidationResult.success()
