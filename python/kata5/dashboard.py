from dataclasses import dataclass
from service import DAYS_UNTIL_EVENT_DISCOUNT_TIME


@dataclass(frozen=True)
class DashboardData:
    registrations: int
    revenue: float
    group_bookings: int
    early_bookings: int
    quotes_logged: int


class RegistrationDashboard:
    def build(self, conference, receipts, audit) -> DashboardData:
        revenue = sum(q.total for q in receipts)
        group_bookings = sum(1 for q in receipts if q.attendee.group_size >= 3)
        early_bookings = sum(
            1 for q in receipts if conference.days_until_event >= DAYS_UNTIL_EVENT_DISCOUNT_TIME
        )
        return DashboardData(
            registrations=len(receipts),
            revenue=round(revenue, 2),
            group_bookings=group_bookings,
            early_bookings=early_bookings,
            quotes_logged=len(audit),
        )
