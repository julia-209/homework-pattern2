package org.example.homeworkpattern2.proxy;

/* ---------- Proxy: Кэширующий клиент ---------- */
class CachingProxy implements HttpService {
    private final HttpService realService;
    private final java.util.Map<String, String> cache = new java.util.HashMap<>();

    public CachingProxy(HttpService realService) {
        this.realService = realService;
    }

    @Override
    public String get(String url) {
        // Проверяем кэш
        if (cache.containsKey(url)) {
            System.out.println("   [CachingProxy] Возвращаем из КЭША для " + url);
            return cache.get(url);
        }

        // Если в кэше нет — обращаемся к реальному сервису
        System.out.println("   [CachingProxy] Кэш пуст, обращаемся к сети...");
        String response = realService.get(url);
        cache.put(url, response); // Сохраняем в кэш
        return response;
    }
}
