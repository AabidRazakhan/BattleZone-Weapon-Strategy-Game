public class Rifle extends AbstractWeapon {

    public Rifle() {
        super("Rifle", 50, 5);
    }

    @Override
    public void useWeapon(Enemy enemy) {
        if (!hasAmmo()) {
            System.out.println("Rifle out of ammo! Reload required.");
            return;
        }
        ammo--;
        System.out.println("Rifle fired 💥 Damage: " + damage);
        enemy.takeDamage(damage);
    }
}
