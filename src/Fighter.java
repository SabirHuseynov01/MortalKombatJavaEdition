import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Fighter {
    protected String name;
    protected int health;
    protected int power;
    protected int score;

    public Fighter(String name, int power) {
        this.name = name;
        this.health = 100;
        this.power = Math.max(power, 0);
        this.score = 0;
    }




    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getPower() {
        return power;
    }

    public int getScore() {
        return score;
    }

    public boolean isAlive() {
        return health > 0 && power > 0;
    }

    public void addScore(int amounts) {
        if (amounts > 0) score += amounts;
    }

    public List<Moveset> getMovesets() {
        return new ArrayList<>();
    }

    public final void attack(Fighter opponent,Random random) {
        if (opponent == null) return;

        if (!this.isAlive()) {
            System.out.println("(" + this.name + " fighter not alive)");
            return;
        }

        if (!opponent.isAlive()) {
            System.out.println("(" + opponent.name + " fighter not alive)");
            return;
        }

        applyPowerRule(opponent);

        Moveset chosen = chooseRandom(random);
        if (chosen == null) {
            System.out.println("(" + this.name + " has no movesets)");
            return;
        }

        int damage = Math.max(0, chosen.getDamageHP());
        opponent.health -= damage;
        if (opponent.health < 0) opponent.health = 0;

        addScore(damage);

        System.out.printf("%s -> %s : %s | %s HP -%d (score %d)%n",
                this.name, opponent.name, chosen.getName(),
                opponent.name, damage, opponent.health);

        if (!opponent.isAlive()) {
            System.out.println(">>>" + opponent.name + " is dead)");
        }
    }


    protected void applyPowerRule(Fighter opponent) {
        if (opponent.power > this.power) {
            decreasePowerByPercent(this, 30);
        } else if (opponent.power < this.power) {
            decreasePowerByPercent(this, 10);
        } else {
            decreasePowerByPercent(this, 5);
            decreasePowerByPercent(opponent, 5);
        }
    }

    protected void decreasePowerByPercent(Fighter fighter, int percent) {
        int decrease = (fighter.power * percent) / 100;
        fighter.power -= decrease;
        if (fighter.power < 0) fighter.power = 0;
    }

    protected Moveset chooseRandom(Random random) {
        List<Moveset> movesets = getMovesets();
        if (movesets == null || movesets.isEmpty()) return null;
        return movesets.get(random.nextInt(movesets.size()));
    }

    public String status() {
        return String.format("%s | health=%d | power=%d | score=%d | alive=%s",
                name, health, power, score, isAlive());
    }

    public abstract List<Moveset> getMoves();
}
