from models import Attendee, Conference
from service import RegistrationService


def main():
    conference = Conference("SE-27", "Software Engineering Day", 45)
    service = RegistrationService(conference)
    attendees = [
        Attendee("Alan Turing", "alan@example.org", "standard", 1, True),
        Attendee("Margaret Hamilton", "margaret@example.org", "student", 3, False),
    ]
    for attendee in attendees:
        quote = service.quote(attendee)
        print(f"Quote for {attendee.name}: EUR {quote.total:.2f}")
        service.register(quote)
    print("Dashboard:", service.get_dashboard())


if __name__ == "__main__":
    main()
