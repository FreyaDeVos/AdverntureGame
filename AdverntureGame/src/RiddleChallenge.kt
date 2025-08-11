// RiddleChallenge.kt
class RiddleChallenge: Challenge() {
    override fun solve() {
        println("Gilles De Coster is famous as host of the show")
        println("But do you also know his age? (being off by max 3 years is allowed)")

        val correctAnswers = setOf<Int>(37, 38, 39, 40, 41, 42, 43)
        val userGuess = readLine()!!

        // Convert string to Int voor vergelijking
        success = correctAnswers.contains(userGuess.toInt())
    }

    override fun succeeded() {
        println("Waw, great riddle skills!")
    }

    override fun failed() {
        println("Hmm, I'd practise riddles a little more")
    }
}