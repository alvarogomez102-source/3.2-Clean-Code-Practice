class PromotionBanner:
    def text(self, cart):
        if cart.country != "ES":
            return "International shipping applies"
        if cart.subtotal >= 50:
            return "Free shipping unlocked"
        return f"Spend EUR {50 - cart.subtotal:.2f} more for free shipping"
