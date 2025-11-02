package com.bodnar.droidbattle.droids; // <-- Зміни на твій пакет

/**
 * Дроїд-Снайпер.
 * Мало здоров'я, але високий урон і шанс завдати критичного удару.
 */
public class SniperDroid extends Droid {

    private final double CRIT_CHANCE = 0.30; // 30% шанс криту

    public SniperDroid(String name) {
        // super(name, health, damage)
        super(name, 80, 35); // 80 HP, 35 DMG
    }

    /**
     * Перевизначаємо (Override) метод атаки.
     * Снайпер має шанс завдати подвійного урону.
     */
    @Override
    public int attack(Droid target) {
        // this.random ми успадкували з базового класу Droid
        if (this.random.nextDouble() < CRIT_CHANCE) {
            // Крит! Урон x2
            int critDamage = this.damage * 2;
            System.out.println(">>> КРИТИЧНИЙ ПОСТРІЛ! " + this.name + " завдає " + critDamage + " урону! <<<");
            target.takeDamage(critDamage);
            return critDamage;
        } else {
            // Якщо не крит, просто викликаємо звичайну атаку
            // super.attack() - це оригінальний метод з класу Droid
            return super.attack(target);
        }
    }

    /**
     * Перевизначаємо toString(), щоб додати інформацію про шанс криту.
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" (Crit: %.0f%%)", this.CRIT_CHANCE * 100);
    }
}