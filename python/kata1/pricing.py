from dataclasses import dataclass
from typing import NamedTuple

from discount import DiscountRules


class CalculationResult(NamedTuple):
    total: float
    discount: float


class PriceCalculator:
    def __init__(self, rules: DiscountRules | None = None):
        self.rules = rules or DiscountRules()

    def calc(self, sale) -> CalculationResult:
        total = self.calc_total(sale)
        discount = self.calc_discount(sale, total)
        return CalculationResult(round(total - discount, 2), discount)

    def calc_total(self, sale) -> float:
        return sum(item.price * item.quantity for item in sale.items)

    def calc_discount(self, sale, total: float) -> float:
        return self.rules.amount(sale, total)