from types import MappingProxyType

ROOM_TYPES = MappingProxyType({
    "standard": 75,
    "sea_view": 110,
    "suite": 180
})

BREAKFAST_RATE = 12


from dataclasses import dataclass


@dataclass(frozen=True)
class RoomRateTable:
    def rate_for(self, room_type: str) -> int:
        if room_type in ROOM_TYPES:
            return ROOM_TYPES[room_type]
        raise ValueError("Unknown room type")
