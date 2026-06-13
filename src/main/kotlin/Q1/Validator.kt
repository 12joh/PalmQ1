package Q1

object Validator {
    private fun overlaps(a: Booking, b: Booking): Boolean =
        a.start < b.end && a.end > b.start

    private fun isAvailable(venueId: String, roomId: String, start: java.time.Instant, end: java.time.Instant): Boolean {
        val candidate = Booking(venueId = venueId, roomId = roomId, start = start, end = end, customerEmail = "")
        return InMemoryRepo.findByRoom(venueId, roomId).none { overlaps(candidate, it) }
    }

    fun createIfAvailable(b: Booking): Boolean {
        synchronized(InMemoryRepo) {
            if (!isAvailable(b.venueId, b.roomId, b.start, b.end)) return false
            InMemoryRepo.add(b)
            return true
        }
    }
}
