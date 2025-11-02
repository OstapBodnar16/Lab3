package com.bodnar.droidbattle.main; // <-- Зміни на твій пакет

// Імпортуємо всі наші класи з інших пакетів
import com.bodnar.droidbattle.battle.BattleArena;
import com.bodnar.droidbattle.droids.Droid;
import com.bodnar.droidbattle.droids.SniperDroid;
import com.bodnar.droidbattle.droids.WarriorDroid;
import com.bodnar.droidbattle.service.BattleRecorder;

// Імпортуємо утиліти Java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Головний клас програми.
 * Містить консольне меню та керує логікою гри.
 */
public class Main {

    // Зберігаємо всіх створених дроїдів тут
    private static List<Droid> droidArsenal = new ArrayList<>();

    // Створюємо об'єкти, які будуть нам потрібні
    private static Scanner scanner = new Scanner(System.in);
    private static BattleArena arena = new BattleArena();
    private static BattleRecorder recorder = new BattleRecorder();

    /**
     * Головний метод, точка входу в програму.
     */
    public static void main(String[] args) {
        // Головний цикл програми
        while (true) {
            showMenu();
            int choice = getUserChoice();

            // Обробляємо вибір користувача
            switch (choice) {
                case 1:
                    createDroid();
                    break;
                case 2:
                    showDroids();
                    break;
                case 3:
                    startFight1v1();
                    break;
                case 4:
                    startFightTeam(); // <--- ОНОВЛЕНО
                    break;
                case 5:
                    recorder.saveBattle(arena.getBattleLog());
                    break;
                case 6:
                    recorder.replayBattle();
                    break;
                case 0:
                    System.out.println("Дякуємо за гру! Вихід з програми...");
                    return; // Завершуємо програму
                default:
                    System.out.println("Невірний вибір. Будь ласка, спробуйте ще раз.");
            }
        }
    }

    /**
     * Показує головне меню.
     */
    private static void showMenu() {
        System.out.println("\n--- ⚔️  МЕНЮ ГРИ 'БИТВА ДРОЇДІВ' ⚔️ ---");
        System.out.println("1. Створити дроїда");
        System.out.println("2. Показати список моїх дроїдів");
        System.out.println("3. Запустити бій 1 на 1");
        System.out.println("4. Запустити бій Команда-на-Команду");
        System.out.println("5. Записати останній бій у файл");
        System.out.println("6. Відтворити останній бій з файлу");
        System.out.println("0. Вийти з програми");
        System.out.print("Ваш вибір: ");
    }

    /**
     * Безпечно зчитує вибір користувача (число).
     */
    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть число.");
            return -1; // Повертаємо -1, щоб switch-кейс його проігнорував
        }
    }

    /**
     * Логіка створення нового дроїда.
     */
    private static void createDroid() {
        System.out.println("\n--- Створення дроїда ---");
        System.out.println("Оберіть тип дроїда:");
        System.out.println("1. Warrior (150 HP, 20 DMG, 5 Armor)");
        System.out.println("2. Sniper (80 HP, 35 DMG, 30% Crit)");
        int type = getUserChoice();

        System.out.print("Введіть ім'я для вашого дроїда: ");
        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Ім'я не може бути порожнім.");
            return;
        }

        Droid droid = null;
        switch (type) {
            case 1:
                droid = new WarriorDroid(name);
                break;
            case 2:
                droid = new SniperDroid(name);
                break;
            default:
                System.out.println("Невірний тип дроїда.");
                return;
        }

        droidArsenal.add(droid);
        System.out.println("✅ Дроїд успішно створений: " + droid);
    }

    /**
     * Показує список всіх створених дроїдів.
     */
    private static void showDroids() {
        if (droidArsenal.isEmpty()) {
            System.out.println("\nВаш арсенал порожній. Спочатку створіть дроїда.");
            return;
        }
        System.out.println("\n--- 🤖 Ваш Арсенал Дроїдів 🤖 ---");
        for (int i = 0; i < droidArsenal.size(); i++) {
            System.out.println(i + ". " + droidArsenal.get(i));
        }
    }

    /**
     * Логіка бою 1 на 1.
     */
    private static void startFight1v1() {
        if (droidArsenal.size() < 2) {
            System.out.println("\nПотрібно щонайменше 2 дроїди для бою.");
            return;
        }

        System.out.println("\n--- Оберіть бійців для бою 1v1 ---");
        showDroids();

        System.out.print("Оберіть першого бійця (введіть номер): ");
        int index1 = getUserChoice();

        System.out.print("Оберіть другого бійця (введіть номер): ");
        int index2 = getUserChoice();

        // Перевірка індексів
        if (index1 == index2) {
            System.out.println("Дроїд не може битися сам з собою!");
            return;
        }
        if (index1 < 0 || index2 < 0 || index1 >= droidArsenal.size() || index2 >= droidArsenal.size()) {
            System.out.println("Невірні номери бійців.");
            return;
        }

        // ВАЖЛИВО: Ми створюємо "свіжі" копії дроїдів для бою,
        // щоб оригінали в арсеналі не "вмирали".
        Droid d1 = createNewDroidInstance(droidArsenal.get(index1));
        Droid d2 = createNewDroidInstance(droidArsenal.get(index2));

        arena.fight1v1(d1, d2);
    }

    /**
     * Допоміжний метод, що створює нову "свіжу" копію дроїда
     * на основі "шаблону" з арсеналу.
     */
    private static Droid createNewDroidInstance(Droid template) {
        if (template instanceof WarriorDroid) {
            return new WarriorDroid(template.getName());
        } else if (template instanceof SniperDroid) {
            return new SniperDroid(template.getName());
        } else {
            // На випадок, якщо ми додамо інші типи
            // Використовуємо getHealth() для отримання базового здоров'я,
            // але нам також потрібен базовий урон.
            // Це вказує на те, що нам може знадобитись кращий спосіб копіювання,
            // але для цієї лаби підійде і так.
            return new Droid(template.getName(), template.getHealth(), 10); // 10 damage as fallback
        }
    }

    // -----------------------------------------------------------------
    // --- НОВІ МЕТОДИ ДЛЯ КОМАНДНОГО БОЮ ---
    // -----------------------------------------------------------------

    /**
     * Логіка бою Команда-на-Команду.
     */
    private static void startFightTeam() {
        if (droidArsenal.isEmpty()) {
            System.out.println("\nСпочатку створіть дроїдів в арсеналі!");
            return;
        }

        System.out.println("\n--- ⚔️ Формування Команд ⚔️ ---");

        // Формуємо Команду 1
        System.out.println("--- Збір Команди 1 ---");
        List<Droid> team1 = formTeam("Команда 1");
        if (team1.isEmpty()) {
            System.out.println("Команда 1 не може бути порожньою. Бій скасовано.");
            return;
        }

        // Формуємо Команду 2
        System.out.println("\n--- Збір Команди 2 ---");
        List<Droid> team2 = formTeam("Команда 2");
        if (team2.isEmpty()) {
            System.out.println("Команда 2 не може бути порожньою. Бій скасовано.");
            return;
        }

        // Запускаємо бій
        arena.fightTeam(team1, team2);
    }

    /**
     * Допоміжний метод для формування команди (вибір з арсеналу).
     * @param teamName Назва команди (для виводу в консоль)
     * @return Список "свіжих" копій дроїдів для бою
     */
    private static List<Droid> formTeam(String teamName) {
        List<Droid> team = new ArrayList<>();

        while (true) {
            System.out.println("\nОберіть дроїда для '" + teamName + "':");
            showDroids(); // Показуємо весь доступний арсенал
            System.out.println("---------------------------------");
            System.out.print("Введіть номер дроїда (або -1, щоб завершити формування): ");

            int choice = getUserChoice();

            if (choice == -1) {
                break; // Завершуємо формування
            }

            // Перевірка індексу
            if (choice < 0 || choice >= droidArsenal.size()) {
                System.out.println("Невірний номер дроїда. Спробуйте ще раз.");
            } else {
                // Створюємо "свіжу" копію дроїда для бою
                Droid droidCopy = createNewDroidInstance(droidArsenal.get(choice));
                team.add(droidCopy);
                System.out.println("✅ " + droidCopy.getName() + " доданий до '" + teamName + "'!");
            }
        }
        System.out.println("--- " + teamName + " сформована: " + team.size() + " бійців. ---");
        return team;
    }
}