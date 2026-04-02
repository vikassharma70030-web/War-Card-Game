import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main game logic for the War card game.
 */
public class WarGame extends Game {
    private GroupOfCards deck;
    private int maxRounds;
    private WarPlayer player1;
    private WarPlayer player2;
    private int roundCount;

    public WarGame(String gameName) {
        super(gameName);
        this.deck = new GroupOfCards(52);
        this.maxRounds = 1000;
        this.roundCount = 0;
        this.player1 = new WarPlayer("P1", "Player 1");
        this.player2 = new WarPlayer("P2", "Player 2");
        addPlayer(player1);
        addPlayer(player2);
        createDeck();
    }

    private void createDeck() {
        for (PlayingCard.Suit suit : PlayingCard.Suit.values()) {
            for (int rank = 2; rank <= 14; rank++) {
                deck.addCard(new PlayingCard(suit, rank));
            }
        }
    }

    public void startGame() {
        deck.shuffle();
        dealCards();
        System.out.println("Game started successfully.");
        System.out.println(player1.getName() + " cards: " + player1.getCardCount());
        System.out.println(player2.getName() + " cards: " + player2.getCardCount());
    }

    private void dealCards() {
        boolean giveToFirst = true;
        while (!deck.isEmpty()) {
            Card card = deck.drawTopCard();
            if (giveToFirst) {
                player1.addCardToPile(card);
            } else {
                player2.addCardToPile(card);
            }
            giveToFirst = !giveToFirst;
        }
    }

    public void playRound() {
        if (!player1.hasCards() || !player2.hasCards()) {
            return;
        }

        roundCount++;
        ArrayList<Card> pot = new ArrayList<>();

        PlayingCard card1 = player1.playTopCard();
        PlayingCard card2 = player2.playTopCard();
        pot.add(card1);
        pot.add(card2);

        System.out.println("\nRound " + roundCount);
        System.out.println(player1.getName() + " plays: " + card1);
        System.out.println(player2.getName() + " plays: " + card2);

        int comparison = card1.compareTo(card2);
        if (comparison > 0) {
            System.out.println(player1.getName() + " wins the round.");
            player1.addWonCards(pot);
        } else if (comparison < 0) {
            System.out.println(player2.getName() + " wins the round.");
            player2.addWonCards(pot);
        } else {
            System.out.println("War condition triggered!");
            handleWar(pot);
        }

        System.out.println(player1.getName() + " now has " + player1.getCardCount() + " cards.");
        System.out.println(player2.getName() + " now has " + player2.getCardCount() + " cards.");
    }

    public void handleWar(ArrayList<Card> pot) {
        while (true) {
            if (player1.getCardCount() < 4) {
                System.out.println(player1.getName() + " does not have enough cards for war.");
                moveAllRemainingCardsToPot(player1, pot);
                moveAllRemainingCardsToPot(player2, pot);
                player2.addWonCards(pot);
                return;
            }

            if (player2.getCardCount() < 4) {
                System.out.println(player2.getName() + " does not have enough cards for war.");
                moveAllRemainingCardsToPot(player1, pot);
                moveAllRemainingCardsToPot(player2, pot);
                player1.addWonCards(pot);
                return;
            }

            for (int i = 0; i < 3; i++) {
                pot.add(player1.playTopCard());
                pot.add(player2.playTopCard());
            }

            PlayingCard warCard1 = player1.playTopCard();
            PlayingCard warCard2 = player2.playTopCard();
            pot.add(warCard1);
            pot.add(warCard2);

            System.out.println(player1.getName() + " war card: " + warCard1);
            System.out.println(player2.getName() + " war card: " + warCard2);

            int comparison = warCard1.compareTo(warCard2);
            if (comparison > 0) {
                System.out.println(player1.getName() + " wins the war.");
                player1.addWonCards(pot);
                return;
            } else if (comparison < 0) {
                System.out.println(player2.getName() + " wins the war.");
                player2.addWonCards(pot);
                return;
            } else {
                System.out.println("Another tie during war. War continues.");
            }
        }
    }

    private void moveAllRemainingCardsToPot(WarPlayer player, ArrayList<Card> pot) {
        while (player.hasCards()) {
            pot.add(player.playTopCard());
        }
    }

    public boolean isGameOver() {
        return !player1.hasCards() || !player2.hasCards() || roundCount >= maxRounds;
    }

    @Override
    public void declareWinner() {
        System.out.println("\nGame Over");
        if (player1.getCardCount() > player2.getCardCount()) {
            System.out.println(player1.getName() + " is the winner.");
        } else if (player2.getCardCount() > player1.getCardCount()) {
            System.out.println(player2.getName() + " is the winner.");
        } else {
            System.out.println("The game ends in a draw.");
        }
    }

    @Override
    public void play() {
        Scanner scanner = new Scanner(System.in);
        startGame();

        while (!isGameOver()) {
            System.out.println("\nPress Enter to play the next round...");
            scanner.nextLine();
            playRound();
        }

        declareWinner();
    }
}
