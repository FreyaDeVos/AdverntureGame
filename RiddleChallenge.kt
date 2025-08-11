class RiddleChallenge {

    var success: Boolean = false // standaard false

    fun solve() {
        println("\n🧠 Riddle Challenge:")
        println("Ik ben zwart-wit en overal rood. Wat ben ik?")

        print("Jouw antwoord: ")
        val answer = readLine()?.lowercase()?.trim()

        if (answer == "krant" || answer == "de krant") {
            succeeded()
        } else {
            failed()
        }
    }

    fun succeeded() {
        success = true
        println("✅ Juist! Je hebt de eerste uitdaging gehaald.")
    }

    fun failed() {
        success = false
        println("❌ Fout! Het juiste antwoord was 'krant'.")
    }
}
