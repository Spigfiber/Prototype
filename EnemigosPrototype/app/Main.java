package app;

import enemy.Enemy;

public class Main {
    public static void main(String[] args) {
        // Creamos un prototipo base: un Goblin
        Enemy goblinPrototype = new Enemy("Goblin", 100, 10);

        // Clonamos 3 enemigos a partir del prototipo
        Enemy e1 = goblinPrototype.cloneEnemy();
        Enemy e2 = goblinPrototype.cloneEnemy();
        Enemy e3 = goblinPrototype.cloneEnemy();

        // Alterar un valor
        e2.setHealth(150);
        e3.setDamage(20);

        // Resultados
    
        System.out.println("Prototipo: " + goblinPrototype);
        System.out.println("Clone 1: " + e1);
        System.out.println("Clone 2: " + e2 + " modificado (salud aumentada)");
        System.out.println("Clone 3: " + e3 + " modificado (daño aumentado)");
    }
}
