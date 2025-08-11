// AdventureGame.kt
class AdventureGame {
    // Collection van alleen de challenges die je hebt
    var challenges = mutableListOf<Challenge>(
        RiddleChallenge(),
        LuckyChallenge()
    )

    // Init block - wordt uitgevoerd wanneer AdventureGame wordt gemaakt
    init {
        // Shuffle de challenges door elkaar
        challenges = challenges.shuffled().toMutableList()
    }

    fun start() {
        println("Start game")

        // Loop door alle challenges heen
        challenges.forEach { challenge ->
            challenge.solve()  // Speel de challenge

            if (challenge.success) {
                challenge.succeeded()  // Challenge gewonnen
            } else {
                challenge.failed()     // Challenge verloren
                lose()                 // Game over
                return                 // Stop het spel
            }
        }

        // Als we hier komen, zijn alle challenges gehaald
        win()
    }

    fun win() {
        println("You just made it to the very end!")
        println("Credits will nog show for at least 25 minutes")
    }

    fun lose() {
        println("I know you don't want to hear this. But you just lost the game")
    }
}