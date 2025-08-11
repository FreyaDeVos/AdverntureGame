class AdventureGame {

    fun start() {
        intro()

        val challenge1 = RiddleChallenge()
        challenge1.solve()

        if (challenge1.success) {
            println("Je hebt Challenge 1 overleefd! 🎉")
        } else {
            println("Game Over! 😢")
        }
    }

    fun intro() {
        println("Welkom bij mijn Adventure Game! 🚀")
        println("Je staat op het punt een reeks uitdagingen te trotseren...")
    }
}
