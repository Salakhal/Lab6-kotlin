

// Définition de la classe Player (Étape 1 & 3)
class Player(val name: String, val surName: String) {
    var totalScore: Int = 0
    var personalBestScore: Int = 0

    // Retourne le prénom et le nom (Étape 1)
    fun fullName(): String {
        return "$name $surName"
    }
}

// Classe utilitaire pour la logique de score (Étape 4)
class Scores {
    fun updateBest(best: Int, current: Int): Int {
        return if (current > best) current else best
    }
}

fun main() {
    // Instanciation des joueurs (Étape 2)
    val p1 = Player("Nicola", "Tesla")
    val p2 = Player("Thomas", "Edison")

    val scoring = Scores()

    // Simulation des niveaux (Étape 5, 6 & Extension)
    val p1Levels = listOf(20, 35, 25)
    val p2Levels = listOf(15, 30, 10)

    // Calcul pour Joueur 1
    for (score in p1Levels) {
        p1.totalScore += score
        p1.personalBestScore = scoring.updateBest(p1.personalBestScore, score)
    }

    // Calcul pour Joueur 2
    for (score in p2Levels) {
        p2.totalScore += score
        p2.personalBestScore = scoring.updateBest(p2.personalBestScore, score)
    }

    // Déterminer le gagnant (Étape 7)
    val winner: Player = if (p1.totalScore >= p2.totalScore) p1 else p2

    // Affichage des résultats (Étape 8)
    println("Winner ${winner.fullName()} with a combined score of ${winner.totalScore}")
    println("Personal Best Score is = ${winner.personalBestScore}")
}