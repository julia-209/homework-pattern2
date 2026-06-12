package org.example.homeworkpattern2.composite;

/* ---------- Точка входа (демо) ---------- */
public class CompositeDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация паттерна Composite ===\n");

        // Создаем подменю "File"
        Menu fileMenu = new Menu("File");
        fileMenu.add(new MenuItem("New", 0.0));
        fileMenu.add(new MenuItem("Open", 0.0));
        fileMenu.add(new MenuItem("Exit", 0.0));

        // Создаем подменю "Edit"
        Menu editMenu = new Menu("Edit");
        editMenu.add(new MenuItem("Copy", 0.0));
        editMenu.add(new MenuItem("Paste", 0.0));

        // Создаем корневое меню и добавляем в него подменю
        Menu mainMenu = new Menu("Main Menu");
        mainMenu.add(fileMenu);
        mainMenu.add(editMenu);

        // Печатаем всё дерево меню с отступами
        System.out.println("--- Структура меню ---");
        mainMenu.print("");

        // Считаем общее количество пунктов
        System.out.println("\n--- Статистика ---");
        int totalItems = mainMenu.getCount();
        System.out.println("Общее количество пунктов меню: " + totalItems);
    }
}