ROOM_TYPES = {
    "standard": 75,
    "sea_view": 110,
    "suite": 180
}
class RoomRateTable:
    def rate_for(self, room_type):
        if room_type in ROOM_TYPES:
            return ROOM_TYPES[room_type]
        raise ValueError("Unknown room type")
