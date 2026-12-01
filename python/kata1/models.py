from dataclasses import dataclass


@dataclass(frozen=True)
class CafeItem:
    name: str
    price: float
    quantity: int

    def __post_init__(self):
        if self.price < 0:
            raise ValueError("Price cannot be negative")
        if self.quantity <= 0:
            raise ValueError("Quantity must be positive")


@dataclass(frozen=True)
class Sale:
    customer: str
    member: bool
    items: list[CafeItem]

    def __post_init__(self):
        if not self.customer:
            raise ValueError("Customer name is required")
        if not self.items:
            raise ValueError("Sale must have at least one item")
