package pnm.devita.ti.classesandcollections

data class OldEvent(
    val title: String,
    val description: String? = null,
    val daypart: String,
    val durationInMinutes: Int
)

fun main() {
    // Membuat objek dari data class OldEvent
    val event = OldEvent(
        title = "Kotlin study",
        description = "Commit to studying Kotlin at least 15 minutes per day",
        daypart = "evening",
        durationInMinutes = 15
    )

    // Mencetak seluruh detail objek 'event'
    println(event)
    println("Program Sandra: ${event.title}")
}
