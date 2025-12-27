class TennisGame1(private val player1Name: String, private val player2Name: String) : TennisGame {

    private var m_score1: Int = 0
    private var m_score2: Int = 0

    override fun wonPoint(playerName: String) {
        if (playerName === "player1")
            m_score1 += 1
        else
            m_score2 += 1
    }

    override fun getScore(): String {
        var score = ""
        var tempScore = 0
        if (m_score1 == m_score2) {
            score = equalScore(m_score1)
        } else if (m_score1 >= 4 || m_score2 >= 4) {
            score = advantageScore(m_score1, m_score2)
        } else {
            score = tempScore(tempScore, score)
        }
        return score
    }

    private fun tempScore(tempScore: Int, score: String): String {
        var tempScore1 = tempScore
        var score1 = score
        for (i in 1..2) {
            if (i == 1)
                tempScore1 = m_score1
            else {
                score1 += "-"
                tempScore1 = m_score2
            }
            when (tempScore1) {
                0 -> score1 += "Love"
                1 -> score1 += "Fifteen"
                2 -> score1 += "Thirty"
                3 -> score1 += "Forty"
            }
        }
        return score1
    }

    private fun advantageScore(mScore1: Int, mScore2: Int): String {
        val minusResult = mScore1 - mScore2
        return when {
            minusResult == 1 -> "Advantage player1"
            minusResult == -1 -> "Advantage player2"
            minusResult >= 2 -> "Win for player1"
            else -> "Win for player2"
        }
    }

    private fun equalScore(mScore: Int): String {
        val score: String = when (mScore) {
            0 -> "Love-All"
            1 -> "Fifteen-All"
            2 -> "Thirty-All"
            else -> "Deuce"
        }
        return score
    }
}
