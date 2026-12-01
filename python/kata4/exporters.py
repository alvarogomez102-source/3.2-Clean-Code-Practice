import csv
import io
import json
import html
from typing import Protocol


class Exporter(Protocol):
    def export(self, records: list[dict]) -> str: ...


class CsvExporter:
    def export(self, records: list[dict]) -> str:
        output = io.StringIO()
        writer = csv.DictWriter(output, fieldnames=["product", "units", "revenue"])
        writer.writeheader()
        writer.writerows(records)
        return output.getvalue()


class JsonExporter:
    def export(self, records: list[dict]) -> str:
        return json.dumps(records, indent=2)


class HtmlExporter:
    def export(self, records: list[dict]) -> str:
        rows = "".join(
            f"<tr><td>{html.escape(str(r['product']))}</td>"
            f"<td>{html.escape(str(r['units']))}</td>"
            f"<td>{html.escape(str(r['revenue']))}</td></tr>"
            for r in records
        )
        return (
            "<table><tr><th>Product</th><th>Units</th><th>Revenue</th></tr>"
            + rows
            + "</table>"
        )


EXPORTERS: dict[str, type[Exporter]] = {
    "csv": CsvExporter,
    "json": JsonExporter,
    "html": HtmlExporter,
}
