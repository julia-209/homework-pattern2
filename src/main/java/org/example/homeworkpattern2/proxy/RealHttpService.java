package org.example.homeworkpattern2.proxy;

/* ---------- Реальный сервис (эмулирует сетевой запрос) ---------- */
class RealHttpService implements HttpService {
    @Override
    public String get(String url) {
        System.out.println("   [RealHttpService] Загрузка " + url + " из сети...");
        try {
            Thread.sleep(1000); // Имитация долгого сетевого запроса (1 секунда)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Содержимое страницы " + url;
    }
}