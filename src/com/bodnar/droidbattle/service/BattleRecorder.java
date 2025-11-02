package com.bodnar.droidbattle.service; // <-- Зміни на твій пакет

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collections;
import java.util.List;

/**
 * Клас для запису логу бою у файл та відтворення з файлу.
 */
public class BattleRecorder {

    // Назва файлу, куди будемо зберігати лог
    private static final String FILE_NAME = "battle_log.txt";

    /**
     * Зберігає список рядків (лог бою) у файл.
     * @param battleLog лог бою
     */
    public void saveBattle(List<String> battleLog) {
        if (battleLog == null || battleLog.isEmpty()) {
            System.out.println("Лог бою порожній. Нічого зберігати.");
            return;
        }

        try {
            // Files.write запише всі рядки у файл.
            // StandardOpenOption.CREATE: створить файл, якщо його немає.
            // StandardOpenOption.TRUNCATE_EXISTING: перезапише файл, якщо він існує.
            Files.write(Paths.get(FILE_NAME), battleLog, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("✅ Бій успішно збережено у файл: " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Помилка збереження файлу: " + e.getMessage());
        }
    }

    /**
     * Зчитує лог бою з файлу та виводить його в консоль.
     */
    public List<String> replayBattle() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_NAME));

            System.out.println("\n--- ⏯️ ПОЧАТОК ВІДТВОРЕННЯ БОЮ З ФАЙЛУ ---");
            for (String line : lines) {
                System.out.println(line);

                // Робимо невелику паузу, щоб імітувати "відтворення"
                Thread.sleep(500); // 500 мілісекунд (0.5 сек)
            }
            System.out.println("--- ⏹️ КІНЕЦЬ ВІДТВОРЕННЯ ---\n");

            return lines;

        } catch (IOException e) {
            System.err.println("Помилка читання файлу: " + e.getMessage());
        } catch (InterruptedException e) {
            // Ця помилка виникне, якщо потік буде перервано під час Thread.sleep()
            System.err.println("Відтворення перервано: " + e.getMessage());
        }
        return Collections.emptyList(); // Повертаємо порожній список у разі помилки
    }
}