package abstraction;
import implementation.PlayerTactics;

public class Forward extends Player {
    public Forward(String name, PlayerTactics tactics) {
        super(name, tactics);
    }
    @Override
    public void playMatch() {
        System.out.println("\n " + name + " (FORWARD) ");

        System.out.println("Primary role is Attack:");
        tactics.handleBall("abstraction.Forward");

        System.out.println("Defence:");
        tactics.defendZone("abstraction.Forward");
    }
}