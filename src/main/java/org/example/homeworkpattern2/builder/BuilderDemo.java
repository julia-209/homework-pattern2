package org.example.homeworkpattern2.builder;

/* ---------- Точка входа (демо) ---------- */
public class BuilderDemo {
    public static void main(String[] args) {
        System.out.println("=== Сборка ПК через Builder ===\n");

        // 1. Бюджетная конфигурация (используем только обязательные поля + ОЗУ)
        GamingPC budgetPc = new GamingPC.Builder("Intel Core i5-13400F", "NVIDIA RTX 4060")
                .ram("16 GB DDR4")
                .build(); // Остальное возьмется из значений по умолчанию

        System.out.println("--- Бюджетная сборка ---");
        System.out.println(budgetPc);

        // 2. Топовая конфигурация (заполняем всё по максимуму)
        GamingPC topPc = new GamingPC.Builder("Intel Core i9-14900K", "NVIDIA RTX 5090")
                .ram("64 GB DDR5")
                .ssd("2 TB NVMe Gen5")
                .liquidCooling(true)
                .rgbLighting(true)
                .build();

        System.out.println("--- Топовая сборка ---");
        System.out.println(topPc);
    }
}
