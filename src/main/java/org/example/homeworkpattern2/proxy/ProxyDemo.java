package org.example.homeworkpattern2.proxy;

/* ---------- Точка входа (демо) ---------- */
public class ProxyDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация кэширующего Proxy ===\n");

        // Создаем реальный сервис и оборачиваем его в прокси
        HttpService service = new CachingProxy(new RealHttpService());

        String url = "https://example.com";

        // Первый вызов — будет реальный запрос (долгий)
        System.out.println("--- Первый вызов (должен быть медленным) ---");
        long start1 = System.currentTimeMillis();
        String result1 = service.get(url);
        long time1 = System.currentTimeMillis() - start1;
        System.out.println("Результат: " + result1);
        System.out.println("Время: " + time1 + " мс\n");

        // Второй вызов того же URL — должен быть мгновенным (из кэша)
        System.out.println("--- Второй вызов того же URL (должен быть мгновенным) ---");
        long start2 = System.currentTimeMillis();
        String result2 = service.get(url);
        long time2 = System.currentTimeMillis() - start2;
        System.out.println("Результат: " + result2);
        System.out.println("Время: " + time2 + " мс\n");

        // Третий вызов другого URL — снова будет медленным
        System.out.println("--- Третий вызов другого URL (снова медленный) ---");
        long start3 = System.currentTimeMillis();
        String result3 = service.get("https://google.com");
        long time3 = System.currentTimeMillis() - start3;
        System.out.println("Результат: " + result3);
        System.out.println("Время: " + time3 + " мс\n");

        // Итоговая статистика
        System.out.println("=== Итог ===");
        System.out.println("Первый запрос: " + time1 + " мс (реальный)");
        System.out.println("Второй запрос: " + time2 + " мс (из кэша)");
        System.out.println("Третий запрос: " + time3 + " мс (реальный, другой URL)");
    }
}