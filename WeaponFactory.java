public class WeaponFactory {

    public static Weapon getWeapon(int choice) {
        if (choice == 1) {
            return new Pistol();
        } else if (choice == 2) {
            return new Rifle();
        }
        return null;
    }
}
