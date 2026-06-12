package org.example.homeworkpattern2.bridge;

/* ---------- Абстракция (Abstraction): Фигуры ---------- */
abstract class Shape {
    // Ссылка на реализацию (это и есть "Мост")
    protected Color color;

    // Конструктор принимает цвет, связывая абстракцию с реализацией
    protected Shape(Color color) {
        this.color = color;
    }

    // Абстрактный метод отрисовки
    public abstract void draw();
}
