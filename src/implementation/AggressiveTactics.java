package implementation;

public class AggressiveTactics implements PlayerTactics {
    @Override
    public void handleBall(String Role) {
        System.out.printf(" Attempts a dribble.\n", Role);
    }
    @Override
    public void defendZone(String Role) {
        System.out.printf(" Aggressively in tackles.\n", Role);
    }
}
