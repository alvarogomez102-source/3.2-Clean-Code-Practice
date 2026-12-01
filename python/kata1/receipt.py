DISCOUNT_APPLIED_MESSAGE = "Member discount applied"


class ReceiptPrinter:
    def format_receipt(self, sale, total: float, discount: float) -> str:
        lines = []
        if discount > 0:
            lines.append(DISCOUNT_APPLIED_MESSAGE)
        lines.append(f"Receipt for {sale.customer}")
        for item in sale.items:
            lines.append(f"{item.quantity} x {item.name}: EUR {item.price * item.quantity:.2f}")
        lines.append(f"Discount: EUR {discount:.2f}")
        lines.append(f"Total: EUR {total:.2f}")
        return "\n".join(lines)

    def print_receipt(self, sale, total: float, discount: float) -> None:
        print(self.format_receipt(sale, total, discount))
