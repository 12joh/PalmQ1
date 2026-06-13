package Q1.Q1

import Q1.Booking
import Q1.InMemoryRepo
import Q1.Validator
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.Instant

class ValidatorTest {
    @BeforeEach
    fun setup() {
        InMemoryRepo.clear()
    }

    @Test
    fun `allows back to back bookings`() {
        val venue = "venue1"
        val room = "roomA"
        val t0 = Instant.parse("2026-06-12T12:00:00Z")

        val b1 = Booking(venue, room, t0, t0.plusSeconds(3600), "alice@example.com")
        val b2 = Booking(venue, room, t0.plusSeconds(3600), t0.plusSeconds(7200), "bob@example.com")

        assertTrue(Validator.createIfAvailable(b1))
        assertTrue(Validator.createIfAvailable(b2))
    }

    @Test
    fun `rejects overlapping bookings`() {
        val venue = "venue1"
        val room = "roomA"
        val t0 = Instant.parse("2026-06-12T12:00:00Z")

        val b1 = Booking(venue, room, t0, t0.plusSeconds(3600), "alice@example.com")
        val bOverlap = Booking(venue, room, t0.plusSeconds(1800), t0.plusSeconds(5400), "carol@example.com")

        assertTrue(Validator.createIfAvailable(b1))
        assertFalse(Validator.createIfAvailable(bOverlap))
    }

    @Test
    fun `allows multiple chained adjacent bookings`() {
        val venue = "venue1"
        val room = "roomB"
        val t0 = Instant.parse("2026-06-12T08:00:00Z")

        val b1 = Booking(venue, room, t0, t0.plusSeconds(3600), "a@example.com")
        val b2 = Booking(venue, room, t0.plusSeconds(3600), t0.plusSeconds(7200), "b@example.com")
        val b3 = Booking(venue, room, t0.plusSeconds(7200), t0.plusSeconds(10800), "c@example.com")

        assertTrue(Validator.createIfAvailable(b1))
        assertTrue(Validator.createIfAvailable(b2))
        assertTrue(Validator.createIfAvailable(b3))
    }
}
