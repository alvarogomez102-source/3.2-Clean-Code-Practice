class QuotePrinter:
    def format_quote(self, quote, banner: str) -> str:
        lines = [
            f"Subtotal: EUR {quote.subtotal:.2f}",
            f"Shipping: EUR {quote.shipping:.2f}",
            f"Total: EUR {quote.total:.2f}",
            banner,
        ]
        return "\n".join(lines)

    def print_quote(self, quote, banner: str) -> None:
        print(self.format_quote(quote, banner))
