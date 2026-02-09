public class Enemy {

    protected String type;
    protected int health;

    public Enemy(String type, int health) {
        this.type = type;
        this.health = health;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
        System.out.println(type + " Health: " + health);
    }

    public boolean isAlive() {
        return health > 0;
    }
}
