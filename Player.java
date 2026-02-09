public class Player {

    private String name;
    private Weapon weapon;
    private int score = 0;

    public Player(String name, Weapon weapon) {
        this.name = name;
        this.weapon = weapon;
    }

    public void attack(Enemy enemy) {
        weapon.useWeapon(enemy);
        if (!enemy.isAlive()) {
            score += 10;
            System.out.println("Enemy defeated! 🏆 Score: " + score);
        }
    }

    public void reloadWeapon() {
        weapon.reload();
    }
}
