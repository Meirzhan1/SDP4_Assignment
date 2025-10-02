package implementation;

public class PragmaticTactics implements PlayerTactics {
    @Override
    public void handleBall(String Role) {
        System.out.printf("  Makes short passes.\n", Role);
    }
    @Override
    public void defendZone(String Role) {
        System.out.printf("  Waits for opponent mistakes.\n", Role);
    }
}