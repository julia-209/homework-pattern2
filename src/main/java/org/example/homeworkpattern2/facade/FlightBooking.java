package org.example.homeworkpattern2.facade;

class FlightBooking {
    public void book() {
        System.out.println("   ✈️  [FlightBooking] Бронирование авиабилетов...");
    }
    public void cancel() {
        System.out.println("   ✈️  [FlightBooking] Отмена бронирования авиабилетов...");
    }
}