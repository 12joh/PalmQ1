Issue 1 
Legacy problem: different methods used different comparisons (one used <=/>= while overlaps used </>), so end == start was sometimes treated as a conflict and sometimes not.
How this version avoids it: uses a single, consistent half-open interval convention [start, end) everywhere, implemented as a.start < b.end && a.end > b.start. That explicitly allows back-to-back bookings where one booking's end == the next booking's start.

Issue 2

Legacy problem: availability was determined by reading existing bookings and later persisting the new booking in separate operations, allowing concurrent requests to both see availability and both insert conflicting bookings.
How this version avoids it: performs the availability check and the insert inside a synchronized block on the in-memory repository (atomic check-and-insert). In production you should replace this with a database transaction or constraint (e.g., row locking or a DB-enforced overlap check) for correctness under concurrency.