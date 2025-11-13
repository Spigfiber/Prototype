package prototype;

import enemy.Enemy;

public interface Prototype {
    // Devuelve un clon del prototipo como un nuevo Enemy.
    Enemy cloneEnemy();
}