import csv
from dataclasses import fields
from pathlib import Path


class CsvRegistrationStore:
    def __init__(self, file_path: str | Path = "registrations.csv"):
        self.file_path = Path(file_path)

    def save(self, conference, attendee, amount) -> None:
        new_file = not self.file_path.exists()
        field_names = [f.name for f in fields(conference)] + \
                      [f.name for f in fields(attendee)] + ["total"]
        with self.file_path.open("a", newline="", encoding="utf-8") as file:
            writer = csv.writer(file)
            if new_file:
                writer.writerow(field_names)
            row = [getattr(conference, f.name) for f in fields(conference)] + \
                  [getattr(attendee, f.name) for f in fields(attendee)] + [amount]
            writer.writerow(row)
