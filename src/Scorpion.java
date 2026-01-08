import java.util.List;

public class Scorpion extends Fighter {
    private final List<Moveset> moveset = List.of(
            new Moveset("Spear", 15),
            new Moveset("Blazing Charge", 20),
            new Moveset("Twisted Kyo", 30),
            new Moveset("Flame-Port", 30),
            new Moveset("Devouring Flame", 25),
            new Moveset("Kyo Snag",35 )
    );

    public Scorpion() {
        super("Scorpion", 70);
    }

    @Override
    public List<Moveset> getMovesets() {
        return moveset;
    }

    @Override
    public List<Moveset> getMoves() {
        return moveset;
    }
}
