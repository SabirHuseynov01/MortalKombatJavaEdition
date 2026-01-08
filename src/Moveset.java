public class Moveset {
    private final String name;
    private final int damageHP;

    public Moveset(String name, int damageHP) {
        this.name = name;
        this.damageHP = damageHP;
    }

    public String getName() {
        return name;
    }

    public int getDamageHP() {
        return damageHP;
    }

    @Override
    public String toString() {
        return name + " (Damage " + damageHP + " HP)";
    }
}
