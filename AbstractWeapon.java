public abstract class AbstractWeapon implements Weapon {

    protected String name;
    protected int damage;
    protected int ammo;

    public AbstractWeapon(String name, int damage, int ammo) {
        this.name = name;
        this.damage = damage;
        this.ammo = ammo;
    }

    public boolean hasAmmo() {
        return ammo > 0;
    }

    @Override
    public void reload() {
        ammo = 10;
        System.out.println(name + " reloaded 🔄 Ammo: " + ammo);
    }
}
