package abstraction;
import implementation.PlayerTactics;

public class Defender extends Player {
    public Defender(String name, PlayerTactics tactics) {
        super(name, tactics);
    }
    @Override
    public void playMatch() {
        System.out.println("\n" + name + " (DEFENDER) ");

        System.out.println("Primary Role is Defence:");
        tactics.defendZone("abstraction.Defender");

        System.out.println("Attack:");
        tactics.handleBall("abstraction.Defender");
    }
}