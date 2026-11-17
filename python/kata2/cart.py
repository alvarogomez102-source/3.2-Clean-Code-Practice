from promotions import PromotionBanner
from quote import ShippingQuote
from shipping import ShippingCalculator
from printer import QuotePrinter


class Cart:
    def __init__(self, country, items):
        self.country = country
        self.items = list(items)
        self.subtotal = None
        self.calculate()

    def calculate(self):
        self.subtotal = round(
            sum(item.price * item.quantity for item in self.items), 2
        )
        if self.subtotal is None:
            raise RuntimeError("Call calculate() self.subtotal is None")

    def shipping(self):
        return ShippingCalculator().cost(self)

    def banner(self):
        return PromotionBanner().text(self)

    def print_quote(self):
        quote = ShippingQuote(self.subtotal, self.shipping(), self.subtotal + self.shipping())
        QuotePrinter().print_quote(quote, self.banner())
