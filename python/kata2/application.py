from cart import Cart
from item import CartItem


class CartApplication:
    def run(self):
        cart = Cart(
            "ES",
            [
                CartItem("Notebook", 12.50, 2),
                CartItem("Headphones", 30.00, 1),
            ]
        )
        cart.print_quote()
