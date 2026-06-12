package org.example.homeworkpattern2.bridge;

/* ---------- Уточненная абстракция: Конкретные фигуры ---------- */
class Circle extends Shape {
    public Circle(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        // Делегируем формирование строки объекту цвета (полиморфизм!)
        System.out.println("Отрисовка: " + color.apply("Круг"));
    }
}

class Square extends Shape {
    public Square(Color color) {
        super(color);
    }

    @Override
    public void draw() {
        System.out.println("Отрисовка: " + color.apply("Квадрат"));
    }
}

/* ---------- Точка входа (демо) ---------- */
public class BridgeDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация паттерна Bridge ===\n");

        // 1. Создаем цвета (реализации)
        Color red = new Red();
        Color blue = new Blue();
        Color green = new Green();

        // 2. Свободно комбинируем фигуры и цвета через конструктор
        // Никаких классов RedCircle или BlueSquare не создано!
        Shape redCircle = new Circle(red);
        Shape blueSquare = new Square(blue);
        Shape greenCircle = new Circle(green);

        // 3. Клиентский код работает только через полиморфизм (интерфейс Shape)
        // Никаких instanceof или приведения типов!
        System.out.println("--- Отрисовка фигур ---");
        redCircle.draw();
        blueSquare.draw();
        greenCircle.draw();

        // 4. Демонстрация гибкости: можно поменять цвет у существующей фигуры на лету
        System.out.println("\n--- Изменение цвета на лету ---");
        blueSquare = new Square(green); // Теперь это зеленый квадрат
        blueSquare.draw();
    }
}