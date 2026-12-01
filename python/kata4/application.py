from job import ExportJob
from sale import Sale


class ExportApplication:
    def run(self):
        sales = [Sale("Keyboard", 3, 45.0), Sale("Mouse", 5, 18.0)]
        job = ExportJob("Weekly sales", sales)
        for fmt in ("csv", "json"):
            content = job.run(fmt)
            print(f"Exported Weekly sales as {fmt.upper()}")
            print(content)
