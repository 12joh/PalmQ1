package Q1

import java.time.Instant

data class Booking(
    val venueId: String,
    val roomId: String,
    val start: Instant,
    val end: Instant,
    val customerEmail: String
)