import java.util.List;

public class NoobSaibot extends Fighter {

    private final List<Moveset> moveset = List.of(
            new Moveset("Shadow Scythe", 10),
            new Moveset("Ghostball", 20),
            new Moveset("Shadow Tackle", 35),
            new Moveset("Shadow Slicer", 25),
            new Moveset("Shadow Slide", 30),
            new Moveset("Teleport", 25)
    );

    public NoobSaibot() {
        super("Noob Saibot", 80);
    }

    public List<Moveset> getMovesets() {
        return moveset;
    }


    @Override
    public List<Moveset> getMoves() {
        return moveset;
    }
}
