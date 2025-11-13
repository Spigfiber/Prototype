
package enemy;

import prototype.Prototype;

public class Enemy implements Prototype {
    private String type;
    private int health;
    private int damage;

    // Constructor
    public Enemy(String type, int health, int damage) {
        this.type = type;
        this.health = health;
        this.damage = damage;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    // Aquí se crea un nuevo objeto Enemy con los mismos valores
    @Override
    public Enemy cloneEnemy() {
        return new Enemy(this.type, this.health, this.damage);
    }

    @Override
    public String toString() {
        return "Enemy{" +
               "type='" + type + '\'' +
               ", health=" + health +
               ", damage=" + damage +
               '}';
    }
}