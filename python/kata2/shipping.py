from constants import (
    DOMESTIC_SHIPPING_COST,
    FREE_SHIPPING_COST,
    FREE_SHIPPING_THRESHOLD,
    INTERNATIONAL_SHIPPING_COST,
)


class ShippingCalculator:
    def cost(self, cart) -> float:
        if cart.country != "ES":
            return INTERNATIONAL_SHIPPING_COST
        if cart.subtotal >= FREE_SHIPPING_THRESHOLD:
            return FREE_SHIPPING_COST
        return DOMESTIC_SHIPPING_COST
