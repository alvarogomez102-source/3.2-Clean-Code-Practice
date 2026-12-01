from dataclasses import dataclass


@dataclass(frozen=True)
class Sale:
    product: str
    units: int
    unit_price: float

    def __post_init__(self):
        if not self.product:
            raise ValueError("Product name is required")
        if self.units <= 0:
            raise ValueError("Units must be positive")
        if self.unit_price < 0:
            raise ValueError("Unit price cannot be negative")
