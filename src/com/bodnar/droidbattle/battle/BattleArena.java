package com.bodnar.droidbattle.battle; // <-- Зміни на твій пакет

import com.bodnar.droidbattle.droids.Droid;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Клас, що відповідає за проведення боїв між дроїдами.
 */
public class BattleArena {

    // Список для збереження повного логу бою
    private List<String> battleLog = new ArrayList<>();
    // Генератор випадкових чисел для командного бою
    private Random random = new Random();

    /**
     * Проводить бій 1 на 1 між двома дроїдами.
     * @param d1 Перший дроїд
     * @param d2 Другий дроїд
     * @return Дроїд-переможець
     */
    public Droid fight1v1(Droid d1, Droid d2) {
        battleLog.clear(); // Очищуємо лог перед початком нового бою
        log("--- 🔥 БІЙ 1v1 ПОЧАТОК! 🔥 ---");
        log(d1.getName() + " [VS] " + d2.getName());
        log("---------------------------------");

        // Бій триває, поки обидва дроїди живі
        while (d1.isAlive() && d2.isAlive()) {

            // --- Хід Дроїда 1 ---
            int damage1 = d1.attack(d2);
            log(d1.getName() + " атакує " + d2.getName() + ", завдаючи " + damage1 + " урону.");
            log("   (Здоров'я " + d2.getName() + ": " + d2.getHealth() + ")");

            if (!d2.isAlive()) {
                log(d2.getName() + " переможений!");
                break; // Бій завершено
            }

            // --- Хід Дроїда 2 ---
            int damage2 = d2.attack(d1);
            log(d2.getName() + " атакує " + d1.getName() + ", завдаючи " + damage2 + " урону.");
            log("   (Здоров'я " + d1.getName() + ": " + d1.getHealth() + ")");

            if (!d1.isAlive()) {
                log(d1.getName() + " переможений!");
                break; // Бій завершено
            }
            log("..."); // Пауза між раундами
        }

        // Визначаємо переможця
        Droid winner = d1.isAlive() ? d1 : d2;
        log("---------------------------------");
        log("--- 🏆 БІЙ ЗАВЕРШЕНО! 🏆 ---");
        log("Переможець: " + winner.getName());

        return winner;
    }

    /**
     * Проводить бій Команда-на-Команду.
     * @param team1 Команда 1
     * @param team2 Команда 2
     */
    public void fightTeam(List<Droid> team1, List<Droid> team2) {
        battleLog.clear();
        log("--- 🔥 БІЙ Команда-на-Команду ПОЧАТОК! 🔥 ---");
        log("Команда 1: " + team1);
        log("Команда 2: " + team2);
        log("-------------------------------------------");

        // Бій триває, поки обидві команди живі
        while (isTeamAlive(team1) && isTeamAlive(team2)) {

            // --- Хід Команди 1 ---
            // Вибираємо, хто б'є і кого б'ють
            Droid attacker1 = getRandomLivingDroid(team1);
            Droid target2 = getRandomLivingDroid(team2);

            if (attacker1 != null && target2 != null) {
                int damage = attacker1.attack(target2);
                log("[Команда 1] " + attacker1.getName() + " атакує " + target2.getName() + ", завдаючи " + damage + " урону.");
                log("   (Здоров'я " + target2.getName() + ": " + target2.getHealth() + ")");
                if (!target2.isAlive()) {
                    log("   " + target2.getName() + " переможений!");
                }
            }

            // Перевірка, чи жива ще Команда 2
            if (!isTeamAlive(team2)) {
                break; // Команда 2 програла
            }

            // --- Хід Команди 2 ---
            Droid attacker2 = getRandomLivingDroid(team2);
            Droid target1 = getRandomLivingDroid(team1);

            if (attacker2 != null && target1 != null) {
                int damage = attacker2.attack(target1);
                log("[Команда 2] " + attacker2.getName() + " атакує " + target1.getName() + ", завдаючи " + damage + " урону.");
                log("   (Здоров'я " + target1.getName() + ": " + target1.getHealth() + ")");
                if (!target1.isAlive()) {
                    log("   " + target1.getName() + " переможений!");
                }
            }
            log("..."); // Пауза між раундами
        }

        log("-------------------------------------------");
        log("--- 🏆 БІЙ ЗАВЕРШЕНО! 🏆 ---");

        // Визначаємо переможця
        if (isTeamAlive(team1)) {
            log("Перемогла Команда 1!");
        } else if (isTeamAlive(team2)) {
            log("Перемогла Команда 2!");
        } else {
            log("Нічия! (Обидві команди переможені)");
        }
    }


    /**
     * Перевіряє, чи є в команді хоча б один живий дроїд.
     * @param team - список дроїдів
     * @return true, якщо хоч один живий
     */
    private boolean isTeamAlive(List<Droid> team) {
        for (Droid droid : team) {
            if (droid.isAlive()) {
                return true; // Знайшли живого
            }
        }
        return false; // Всі мертві
    }

    /**
     * Вибирає випадкового ЖИВОГО дроїда з команди.
     * @param team - список дроїдів
     * @return живий дроїд, або null якщо всі мертві
     */
    private Droid getRandomLivingDroid(List<Droid> team) {
        // Створюємо тимчасовий список живих дроїдів
        List<Droid> livingDroids = new ArrayList<>();
        for (Droid droid : team) {
            if (droid.isAlive()) {
                livingDroids.add(droid);
            }
        }

        if (livingDroids.isEmpty()) {
            return null; // Немає живих дроїдів
        }

        // Повертаємо випадкового дроїда зі списку живих
        return livingDroids.get(random.nextInt(livingDroids.size()));
    }

    /**
     * Допоміжний метод для логування подій.
     * Він одночасно виводить в консоль і зберігає у список.
     */
    private void log(String message) {
        System.out.println(message); // Виводимо в консоль
        battleLog.add(message);      // Зберігаємо в лог для запису у файл
    }

    /**
     * Повертає повний лог останнього бою.
     * @return Список рядків логу
     */
    public List<String> getBattleLog() {
        return battleLog;
    }
}