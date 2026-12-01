from dataclasses import dataclass


MEMBER_DISCOUNT_RATE = 0.10
MIN_SUBTOTAL_FOR_DISCOUNT = 20.0


@dataclass(frozen=True)
class DiscountRules:
    @classmethod
    def amount(cls, sale, subtotal: float) -> float:
        if not sale.member or subtotal < MIN_SUBTOTAL_FOR_DISCOUNT:
            return 0.0
        return round(subtotal * MEMBER_DISCOUNT_RATE, 2)
