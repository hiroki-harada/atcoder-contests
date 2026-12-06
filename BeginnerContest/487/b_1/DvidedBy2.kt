import kotlin.math.*

fun main() {
    val (a, b) = readln().split(" ").map { it.toDouble() }

    if (a * 2 <= b) {
        println(-1)
        return
    }

    val n = ln((a - b * (1.0 - 0.5)) / a) / ln(0.5)
    println(ceil(n).toLong())
}
