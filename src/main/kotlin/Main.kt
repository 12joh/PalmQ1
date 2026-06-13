package org.example

import Q1.Booking
import Q1.InMemoryRepo
import Q1.Validator
import java.time.Instant

fun main() {
    InMemoryRepo.clear()

    val venue = "venue1"
    val room = "roomA"
    val t0 = Instant.parse("2026-06-12T12:00:00Z")

    val b1 = Booking(venue, room, t0, t0.plusSeconds(3600), "alice@example.com")
    val b2 = Booking(venue, room, t0.plusSeconds(3600), t0.plusSeconds(7200), "bob@example.com")
    val bOverlap = Booking(venue, room, t0.plusSeconds(1800), t0.plusSeconds(5400), "carol@example.com")

    println("Add b1 (12:00-13:00): " + Validator.createIfAvailable(b1)) //This is expected to be stored
    println("Add b2 (13:00-14:00, back-to-back): " + Validator.createIfAvailable(b2))  //This is expected to be stored
    println("Add bOverlap (12:30-13:30, overlaps b1): " + Validator.createIfAvailable(bOverlap))  //This is expected not to be stored

    println("\nStored bookings:")
    InMemoryRepo.all().forEach { println(it) }
}