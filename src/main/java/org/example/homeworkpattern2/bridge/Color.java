package org.example.homeworkpattern2.bridge;

/* ---------- Реализация (Implementor): Цвета ---------- */
interface Color {
    // Применяем цвет к названию фигуры
    String apply(String shapeName);
}
