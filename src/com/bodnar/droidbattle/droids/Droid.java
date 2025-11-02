package com.bodnar.droidbattle.droids; // <-- Не забудь змінити на твій пакет

import java.util.Random;

/**
 * Базовий клас, що описує дроїда.
 */
public class Droid {
    protected String name;
    protected int health;
    protected int damage;

    // Генератор випадкових чисел для унікальних здібностей
    protected Random random = new Random();

    public Droid(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }

    /**
     * Метод для атаки іншого дроїда.
     * @param target - дроїд, якого ми атакуємо
     * @return - кількість завданого урону
     */
    public int attack(Droid target) {
        // Стандартна атака завдає базовий урон
        int actualDamage = this.damage;
        target.takeDamage(actualDamage);
        return actualDamage;
    }

    /**
     * Метод для отримання урону.
     * @param damage - урон, який отримує дроїд
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0; // Здоров'я не може бути від'ємним
        }
    }

    /**
     * Перевірка, чи дроїд ще живий.
     * @return true, якщо здоров'я > 0, інакше false
     */
    public boolean isAlive() {
        return this.health > 0;
    }

    // --- Геттери (Getters) ---
    // Вони потрібні для доступу до полів з інших класів

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    /**
     * Метод toString() для гарного виводу в консоль
     * (наприклад, у списку дроїдів).
     */
    @Override
    public String toString() {
        // Використовуємо String.format для чистого форматування
        return String.format("%s (HP: %d, DMG: %d)", this.name, this.health, this.damage);
    }
}