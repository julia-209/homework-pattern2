package org.example.homeworkpattern2.facade;

/* ---------- Фасад (упрощенный интерфейс) ---------- */
class TravelFacade {
    private final FlightBooking flights;
    private final HotelBooking hotel;
    private final CarRental car;

    public TravelFacade() {
        this.flights = new FlightBooking();
        this.hotel = new HotelBooking();
        this.car = new CarRental();
    }

    // Забронировать всё путешествие
    public void planTrip() {
        System.out.println("📋 Планируем путешествие...");
        flights.book();
        hotel.book();
        car.book();
        System.out.println("✅ Путешествие успешно запланировано!\n");
    }

    // Отменить всё путешествие
    public void cancelTrip() {
        System.out.println("❌ Отменяем путешествие...");
        flights.cancel();
        hotel.cancel();
        car.cancel();
        System.out.println("✅ Все бронирования отменены.\n");
    }
}