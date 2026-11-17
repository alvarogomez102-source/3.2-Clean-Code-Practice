class ShippingCalculator:
    def cost(self, cart):
        if cart.country != "ES":
            return 15
        if cart.subtotal >= 50:
            return 0
        return 5
