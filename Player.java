/**
 * Abstract base class for a player.
 */
public abstract class Player {
    private String playerID;
    private String name;

    public Player(String playerID, String name) {
        this.playerID = playerID;
        this.name = name;
    }

    public String getPlayerID() {
        return playerID;
    }

    public String getName() {
        return name;
    }

    public abstract void play();
}
