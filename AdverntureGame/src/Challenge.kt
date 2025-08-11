// Challenge.kt
abstract class Challenge {
    var success = false  // Geen Boolean type nodig

    // OPEN functies met lege body - kunnen overschreven worden
    open fun solve() { }

    open fun succeeded() { }

    open fun failed() { }

    // Helper functie voor dobbelstenen
    protected fun rollDice(sides: Int): Int {
        return (Math.random() * sides + 1).toInt()
    }
}