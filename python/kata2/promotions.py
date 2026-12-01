from constants import (
    FREE_SHIPPING_THRESHOLD,
    FREE_SHIPPING_UNLOCKED_MESSAGE,
    INTERNATIONAL_SHIPPING_MESSAGE,
)


class PromotionBanner:
    def text(self, cart) -> str:
        if cart.country != "ES":
            return INTERNATIONAL_SHIPPING_MESSAGE
        if cart.subtotal >= FREE_SHIPPING_THRESHOLD:
            return FREE_SHIPPING_UNLOCKED_MESSAGE
        return f"Spend EUR {FREE_SHIPPING_THRESHOLD - cart.subtotal:.2f} more for free shipping"
