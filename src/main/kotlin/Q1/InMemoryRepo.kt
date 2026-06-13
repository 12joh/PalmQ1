package Q1

object InMemoryRepo {
    private val store = mutableListOf<Booking>()

    @Synchronized
    fun findByRoom(venueId: String, roomId: String): List<Booking> =
        store.filter { it.venueId == venueId && it.roomId == roomId }

    @Synchronized
    fun add(b: Booking) = store.add(b)

    @Synchronized
    fun clear() = store.clear()

    @Synchronized
    fun all(): List<Booking> = store.toList()
}