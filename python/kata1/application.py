from models import CafeItem, Sale
from pricing import PriceCalculator, CalculationResult
from receipt import ReceiptPrinter


class CafeApplication:
    def run(self):
        sale = Sale(
            "Ada",
            True,
            [
                CafeItem("Coffee", 3.50, 2),
                CafeItem("Sandwich", 8.00, 1),
                CafeItem("Cake", 4.50, 2),
            ],
        )
        result: CalculationResult = PriceCalculator().calc(sale)
        ReceiptPrinter().print_receipt(sale, result.total, result.discount)
