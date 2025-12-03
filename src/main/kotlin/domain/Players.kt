package domain

class Players(val players: List<Player>) {

    fun dealCard(cards: List<Card>) {
        players.forEachIndexed { index, player ->
            player.receiveCard(cards[index])
        }
    }

    fun size() = players.size

    fun playersResult(): Map<String, List<Card>> =
        players.associate { player ->
            player.name to player.showCards()
        }

    fun searchPlayer(name: String): Player? = players.find { it.name == name }

    fun compareToDealer(dealer: Dealer): Map<String, GameResult> =
        players.associate { player ->
            player.name to dealer.compareToPlayer(player)
        }

    fun names(): List<String> = players.map { it.name }

}