/**
 * Represents a standard playing card.
 */
public class PlayingCard extends Card {
    public enum Suit { HEARTS, DIAMONDS, CLUBS, SPADES }

    private Suit suit;
    private int rank;

    public PlayingCard(Suit suit, int rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public int getRank() {
        return rank;
    }

    public int compareTo(PlayingCard other) {
        return Integer.compare(this.rank, other.rank);
    }

    @Override
    public String toString() {
        String rankName;
        switch (rank) {
            case 11:
                rankName = "Jack";
                break;
            case 12:
                rankName = "Queen";
                break;
            case 13:
                rankName = "King";
                break;
            case 14:
                rankName = "Ace";
                break;
            default:
                rankName = String.valueOf(rank);
        }
        return rankName + " of " + suit;
    }
}
