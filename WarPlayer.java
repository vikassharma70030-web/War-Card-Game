import java.util.ArrayList;

/**
 * Represents a player in the War card game.
 */
public class WarPlayer extends Player {
    private GroupOfCards playerPile;

    public WarPlayer(String playerID, String name) {
        super(playerID, name);
        this.playerPile = new GroupOfCards(52);
    }

    @Override
    public void play() {
        // Player actions are controlled by WarGame.
    }

    public PlayingCard playTopCard() {
        return (PlayingCard) playerPile.drawTopCard();
    }

    public boolean hasCards() {
        return !playerPile.isEmpty();
    }

    public void addWonCards(ArrayList<Card> wonCards) {
        playerPile.addCardsToBottom(wonCards);
    }

    public void addCardToPile(Card card) {
        playerPile.addCard(card);
    }

    public int getCardCount() {
        return playerPile.getSize();
    }
}
