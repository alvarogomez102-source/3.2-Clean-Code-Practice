from exporters import EXPORTERS, Exporter


class ExportJob:
    def __init__(self, title: str, sales: list):
        self.title = title
        self.records = [
            {
                "product": sale.product,
                "units": sale.units,
                "revenue": round(sale.units * sale.unit_price, 2)
            } for sale in sales
        ]

    def run(self, format_name: str) -> str:
        if format_name not in EXPORTERS:
            raise ValueError("Unknown format")

        exporter: Exporter = EXPORTERS[format_name]()
        content = exporter.export(self.records)
        return content
