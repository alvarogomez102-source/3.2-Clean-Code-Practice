from promotions import PromotionBanner
from quote import ShippingQuote
from shipping import ShippingCalculator
from printer import QuotePrinter


class Cart:
    def __init__(
        self,
        country,
        items,
        shipping_calculator: ShippingCalculator | None = None,
        promotion_banner: PromotionBanner | None = None,
        quote_printer: QuotePrinter | None = None,
    ):
        self.country = country
        self.items = list(items)
        self.subtotal = round(
            sum(item.price * item.quantity for item in self.items), 2
        )
        self._shipping_calculator = shipping_calculator or ShippingCalculator()
        self._promotion_banner = promotion_banner or PromotionBanner()
        self._quote_printer = quote_printer or QuotePrinter()

    def shipping(self) -> float:
        return self._shipping_calculator.cost(self)

    def banner(self) -> str:
        return self._promotion_banner.text(self)

    def print_quote(self) -> None:
        quote = ShippingQuote(self.subtotal, self.shipping(), self.subtotal + self.shipping())
        self._quote_printer.print_quote(quote, self.banner())
