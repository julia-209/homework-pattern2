package org.example.homeworkpattern2.facade;

/* ---------- Точка входа (демо) ---------- */
public class FacadeDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация паттерна Facade ===\n");

        // Клиент работает только с фасадом, не зная о подсистемах
        TravelFacade travel = new TravelFacade();

        // Планируем путешествие (одним вызовом вместо трёх)
        travel.planTrip();

        // Имитация ситуации: отпуск не подтвердили
        System.out.println("⚠️  Ситуация: отпуск не подтвердили руководством!\n");

        // Отменяем всё путешествие (одним вызовом вместо трёх)
        travel.cancelTrip();
    }
}