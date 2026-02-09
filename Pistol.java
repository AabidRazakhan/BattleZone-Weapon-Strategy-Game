public class Pistol extends AbstractWeapon {

    public Pistol() {
        super("Pistol", 25, 5);
    }

    @Override
    public void useWeapon(Enemy enemy) {
        if (!hasAmmo()) {
            System.out.println("Pistol out of ammo! Reload required.");
            return;
        }
        ammo--;
        System.out.println("Pistol fired 🔫 Damage: " + damage);
        enemy.takeDamage(damage);
    }
}
