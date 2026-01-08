import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class MortalKombat {
    static void main() {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        List<Fighter> fighters = new ArrayList<>();
        fighters.add(new NoobSaibot());
        fighters.add(new Ermac());
        fighters.add(new Scorpion());
        fighters.add(new SubZero());

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║   MORTAL KOMBAT TOURNAMENT       ║");
        System.out.println("╚══════════════════════════════════╝\n");


        System.out.println("Fighters");
        for (int i = 0; i < fighters.size(); i++) {
            System.out.println((i + 1) + ". " + fighters.get(i).getName() +
                    " (HP: " + fighters.get(i).getHealth() +
                    ", Power: " + fighters.get(i).getPower() + ")");

        }

        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║      SEMI-FINAL 1                ║");
        System.out.println("╚══════════════════════════════════╝");

        System.out.print("\nSelect first fighter (1-4): ");
        int semi1_fighter1 = scanner.nextInt() - 1;

        System.out.print("Select second fighter (1-4): ");
        int semi1_fighter2 = scanner.nextInt() - 1;

        if (!isValidChoice(semi1_fighter1, semi1_fighter2, fighters.size())){
            System.out.println("Invalid fighter choice");
            return;
        }

        Fighter semi1_fighter1_obj = fighters.get(semi1_fighter1);
        Fighter semi1_fighter2_obj = fighters.get(semi1_fighter2);

        System.out.println("\n⚔️  " + semi1_fighter1_obj.getName() + " VS " + semi1_fighter2_obj.getName() + " ⚔️\n");
        Fighter winner1 = battle(semi1_fighter1_obj, semi1_fighter2_obj, scanner, random, true);

        System.out.println("\n SEMI-FINAL 1 WINNER: " + winner1.getName());
        System.out.println(winner1.status());


        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║      SEMI-FINAL 2                ║");
        System.out.println("╚══════════════════════════════════╝");

        List<Integer> remainingIndices = new ArrayList<>();
        for (int i = 0; i < fighters.size(); i++) {
            if (i != semi1_fighter1 && i != semi1_fighter2) {
                remainingIndices.add(i);
            }
        }

        System.out.println("\nRemaining fighters");
        for (int idx : remainingIndices) {
            System.out.println((remainingIndices.indexOf(idx) + 1) + " . " +
                    fighters.get(idx).getName());
        }

        System.out.print("\nSelect third fighter (1-2):");
        int choice = scanner.nextInt() - 1;
        int semi2_fighter1 = remainingIndices.get(choice);
        int semi2_fighter2 = remainingIndices.get(1 - choice);

        Fighter semi2_fighter1_obj = fighters.get(semi2_fighter1);
        Fighter semi2_fighter2_obj = fighters.get(semi2_fighter2);

        System.out.println("\n⚔️  " + semi1_fighter1_obj.getName() + " VS " + semi1_fighter2_obj.getName() + " ⚔️\n");
        Fighter winner2 = battle(semi2_fighter1_obj, semi2_fighter2_obj, scanner, random, true);

        System.out.println("\n🏆 SEMI-FINAL 2 WINNER: " + winner2.getName());
        System.out.println(winner2.status());



        winner1.health = 100;
        winner1.power = 85;

        winner2.health = 100;
        winner2.power = 85;



        System.out.println("\n");
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║         🔥 FINAL 🔥              ║");
        System.out.println("╚══════════════════════════════════╝");

        System.out.println("\n🏆 LAST FIGHTERS: ");
        System.out.println("1. " + winner1.getName() + " | " + winner1.status());
        System.out.println("2. " + winner2.getName() + " | " + winner2.status());


        System.out.println("\n⚔️⚔️⚔️  THE LAST FIGHT  ⚔️⚔️⚔️\n");
        Fighter champion = battle(winner1, winner2, scanner, random, true);


        System.out.println("\n");
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║    👑 TOURNAMENT CHAMPION 👑     ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.println("\n🎉🎉🎉 " + champion.getName().toUpperCase() + " 🎉🎉🎉");
        System.out.println(champion.status());


        System.out.println("\\n═══ FINAL STATS ═══");
        for (Fighter fighter : fighters) {
            System.out.println(fighter.status());
        }
        scanner.close();




    }

    //Fight functions
    private static Fighter battle(Fighter fighter1, Fighter fighter2, Scanner scanner, Random random, boolean manual) {
        boolean turn1 = true;

        while (fighter1.isAlive() && fighter2.isAlive()) {
            if (turn1) {
                if (manual) {
                    List<Moveset> moves = fighter1.getMovesets();
                    System.out.println("\n" + fighter1.getName() + " - Select move:");
                    for (int i = 0; i < moves.size(); i++) {
                        System.out.println((i + 1) + ". " + moves.get(i));
                    }
                    System.out.print("Choice (1-" + moves.size() + "): ");
                    int moveChoice = scanner.nextInt() - 1;

                    if (moveChoice >= 0 && moveChoice < moves.size()) {
                        Moveset chosen = moves.get(moveChoice);
                        int damage = chosen.getDamageHP();
                        fighter2.health -= damage;
                        if (fighter2.health < 0) fighter2.health = 0;

                        fighter1.addScore(damage);
                        System.out.printf("\n💥 %s -> %s : %s | Damage -%d HP\n",
                                fighter1.getName(), fighter2.getName(),
                                chosen.getName(), damage);
                        System.out.println("❤️  " + fighter2.getName() + " HP: " + fighter2.getHealth());
                    }
                } else {
                    fighter1.attack(fighter2, random);
                }
            } else {
                System.out.println("\n🤖 " + fighter2.getName() + " is attacking...");
                fighter2.attack(fighter1, random);
                System.out.println("❤️  " + fighter1.getName() + " HP: " + fighter1.getHealth());
            }

            turn1 = !turn1;
        }

        Fighter winner = fighter1.isAlive() ? fighter1 : fighter2;
        Fighter loser = fighter1.isAlive() ? fighter2 : fighter1;

        System.out.println("\n💀 FATALITY! " + winner.getName() + " -> " + loser.getName());

        return winner;
    }

//Validation
    public static boolean isValidChoice(int fighter1, int fighter2, int fightersSize) {
        return fighter1 >= 0 && fighter1 < fightersSize &&
                fighter2 >= 0 && fighter2 < fightersSize &&
                fighter1 != fighter2;
    }
}
