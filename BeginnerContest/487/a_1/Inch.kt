fun main() {
    val (a, b) = readln().split(" ").map { it.toInt() }
    if (a * 2.54 > b) {
        println("A")
    } else {
        println("B")
    }
}
