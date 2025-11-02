package com.bodnar.droidbattle.droids; // <-- Зміни на твій пакет

/**
 * Дроїд-Воїн.
 * Має більше здоров'я та броню, але стандартний урон.
 */
public class WarriorDroid extends Droid { // <-- extends Droid означає "успадковує"

    private int armor; // Унікальне поле - броня

    public WarriorDroid(String name) {
        // Викликаємо конструктор батьківського класу (Droid)
        // super(name, health, damage)
        super(name, 150, 20); // 150 HP, 20 DMG
        this.armor = 5; // Дамо йому 5 броні
    }

    /**
     * Перевизначаємо (Override) метод отримання урону.
     * Броня воїна зменшує вхідний урон.
     */
    @Override
    public void takeDamage(int damage) {
        int actualDamage = damage - armor; // Броня поглинає частину урону
        if (actualDamage < 0) {
            actualDamage = 0; // Броня не може "лікувати"
        }

        // super.takeDamage() викликає оригінальний метод з класу Droid
        super.takeDamage(actualDamage);
    }

    /**
     * Перевизначаємо toString(), щоб додати інформацію про броню.
     */
    @Override
    public String toString() {
        // super.toString() візьме базовий рядок (Ім'я, HP, DMG)
        // і ми просто додамо до нього інфо про броню
        return super.toString() + String.format(" (Armor: %d)", this.armor);
    }
}