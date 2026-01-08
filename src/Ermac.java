import java.util.List;

public class Ermac extends Fighter {

    private final List<Moveset> moveset = List.of(
            new Moveset("Telekinetic Slam", 8),
            new Moveset("Spirit Punch", 30),
            new Moveset("Shrieking Souls", 25),
            new Moveset("Shifting Spirits", 30),
            new Moveset("Witch Slam", 20),
            new Moveset("Hungry Hands", 25)
    );

    public Ermac() {
        super("Ermac", 75);
    }

    public List<Moveset> getMovesets() {
        return moveset;
    }

    @Override
    public List<Moveset> getMoves() {
        return moveset;
    }
}

