package org.example.homeworkpattern2.facade;

class CarRental {
    public void book() {
        System.out.println("   🚗 [CarRental] Бронирование автомобиля...");
    }
    public void cancel() {
        System.out.println("   🚗 [CarRental] Отмена бронирования автомобиля...");
    }
}