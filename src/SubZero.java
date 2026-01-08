import java.util.List;

public class SubZero extends Fighter {
    private final List<Moveset> moveset = List.of(

            new Moveset("Ice Blade", 12),
            new Moveset("Ice Ball", 20),
            new Moveset("Ice Slide", 35),
            new Moveset("Air Diving Glacier", 30),
            new Moveset("Deadly Vapor", 20),
            new Moveset("Ice Clone", 20)
    );

    public SubZero() {
        super("Sub-Zero", 85);
    }

    public List<Moveset> getMovesets() {
        return moveset;
    }

    @Override
    public List<Moveset> getMoves() {
        return moveset;
    }
}
