package abstraction;
import implementation.PlayerTactics;

public abstract class Player {
    protected PlayerTactics tactics;
    protected String name;
    public Player(String name, PlayerTactics tactics) {
        this.name = name;
        this.tactics = tactics;
    }
    public abstract void playMatch();
    public String getName() {
        return name;
    }
}