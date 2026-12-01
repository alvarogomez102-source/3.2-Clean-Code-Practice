import csv
from dataclasses import fields
from pathlib import Path


class CsvBookingStore:
    def __init__(self, file_path: str | Path = "bookings.csv"):
        self.file_path = Path(file_path)

    def save(self, booking, total) -> None:
        new_file = not self.file_path.exists()
        field_names = [f.name for f in fields(booking)] + ["total"]
        with self.file_path.open("a", newline="", encoding="utf-8") as file:
            writer = csv.writer(file)
            if new_file:
                writer.writerow(field_names)
            row = [getattr(booking, f.name) for f in fields(booking)] + [total]
            writer.writerow(row)
