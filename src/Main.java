import abstraction.Defender;
import abstraction.Forward;
import abstraction.Player;
import implementation.AggressiveTactics;
import implementation.PlayerTactics;
import implementation.PragmaticTactics;

public class Main {
    public static void main(String[] args) {
        PlayerTactics aggressive = new AggressiveTactics();
        PlayerTactics pragmatic = new PragmaticTactics();

        System.out.println("Coach say play AGGRESSIVE football:");
        Player aggressiveDefender = new Defender("Pepe", aggressive);
        aggressiveDefender.playMatch();

        Player aggressiveForward = new Forward("Haaland", aggressive);
        aggressiveForward.playMatch();

        System.out.println("\n Coach say play PRAGMATIC football:");

        Player pragmaticDefender = new Defender("Varane", pragmatic);
        pragmaticDefender.playMatch();

        Player pragmaticForward = new Forward("Giroud", pragmatic);
        pragmaticForward.playMatch();

    }
}