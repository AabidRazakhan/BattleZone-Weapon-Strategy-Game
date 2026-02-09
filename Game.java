import java.util.Scanner;

public class Game {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🎮 WEAPON BASED GAME 🎮");
        System.out.println("Choose Weapon:");
        System.out.println("1. Pistol");
        System.out.println("2. Rifle");

        int weaponChoice = sc.nextInt();
        Weapon weapon = WeaponFactory.getWeapon(weaponChoice);

        if (weapon == null) {
            System.out.println("Invalid weapon!");
            return;
        }

        Player player = new Player("Player1", weapon);

        Enemy enemy;
        System.out.println("Choose Enemy:");
        System.out.println("1. Zombie");
        System.out.println("2. Soldier");

        int enemyChoice = sc.nextInt();
        enemy = (enemyChoice == 1) ? new Zombie() : new Soldier();

        while (enemy.isAlive()) {
            System.out.println("\n1. Attack");
            System.out.println("2. Reload");
            System.out.println("3. Exit");

            int action = sc.nextInt();

            if (action == 1) {
                player.attack(enemy);
            } else if (action == 2) {
                player.reloadWeapon();
            } else {
                break;
            }
        }

        System.out.println("🎯 Game Over");
        sc.close();
    }
}
