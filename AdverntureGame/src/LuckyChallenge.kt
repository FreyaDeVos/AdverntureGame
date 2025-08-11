// LuckyChallenge.kt
class LuckyChallenge: Challenge() {
    override fun solve() {
        println("You try to impress the group with your capability to predict the future")
        println("If you fail to predict whether the next dice roll will be low (1-3) or high (4-6) you will lose all your bragging rights and the chance to win the game")

        var userGuess: String
        do {
            println("Pick 'low' or 'high'")
            userGuess = readLine().toString()
        } while (!setOf<String>("low", "high").contains(userGuess))

        val diceResult = rollDice(6)  // Gebruikt de geërfde rollDice functie!
        println("The dice result was $diceResult")

        val allowedResults = if (userGuess == "low") setOf<Int>(1, 2, 3) else setOf(4, 5, 6)
        success = allowedResults.contains(diceResult)
    }

    override fun succeeded() {
        println("Waw, you must own a lucky clover!")
    }

    override fun failed() {
        println("Hmm, I'd avoid Lotto for now...")
    }
}