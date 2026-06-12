package org.example.homeworkpattern2.builder;

/* ---------- Продукт и его Строитель ---------- */
public final class GamingPC {
    // Обязательные поля
    private final String cpu;
    private final String gpu;

    // Опциональные поля (будут иметь значения по умолчанию, если не заданы)
    private final String ram;
    private final String ssd;
    private final boolean liquidCooling;
    private final boolean rgbLighting;

    // Приватный конструктор: доступен только для вложенного Builder
    private GamingPC(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.ram = builder.ram != null ? builder.ram : "8 GB";
        this.ssd = builder.ssd != null ? builder.ssd : "256 GB SSD";
        this.liquidCooling = builder.liquidCooling;
        this.rgbLighting = builder.rgbLighting;
    }

    // Геттеры (класс неизменяем, сеттеров нет)
    public String getCpu() { return cpu; }
    public String getGpu() { return gpu; }
    public String getRam() { return ram; }
    public String getSsd() { return ssd; }
    public boolean isLiquidCooling() { return liquidCooling; }
    public boolean isRgbLighting() { return rgbLighting; }

    /* ---------- Вложенный класс Builder ---------- */
    public static class Builder {
        // Обязательные поля объявляем final, чтобы передать их в конструктор Builder'а
        private final String cpu;
        private final String gpu;

        // Опциональные поля с дефолтными значениями
        private String ram = "8 GB";
        private String ssd = "256 GB SSD";
        private boolean liquidCooling = false;
        private boolean rgbLighting = false;

        // Конструктор Builder'а требует обязательные поля сразу
        public Builder(String cpu, String gpu) {
            if (cpu == null || gpu == null) {
                throw new IllegalArgumentException("CPU и GPU являются обязательными!");
            }
            this.cpu = cpu;
            this.gpu = gpu;
        }

        // Цепочка методов (chaining) для опциональных полей
        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder ssd(String ssd) {
            this.ssd = ssd;
            return this;
        }

        public Builder liquidCooling(boolean liquidCooling) {
            this.liquidCooling = liquidCooling;
            return this;
        }

        public Builder rgbLighting(boolean rgbLighting) {
            this.rgbLighting = rgbLighting;
            return this;
        }

        // Финальный метод, создающий и возвращающий продукт
        public GamingPC build() {
            return new GamingPC(this);
        }
    }

    //метод для вывода описания
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Конфигурация ПК:\n");
        sb.append("   Процессор : ").append(cpu).append("\n");
        sb.append("   Видеокарта: ").append(gpu).append("\n");
        sb.append("   ОЗУ       : ").append(ram).append("\n");
        sb.append("   Накопитель: ").append(ssd).append("\n");
        if (liquidCooling) sb.append("Охлаждение: Жидкостное\n");
        if (rgbLighting) sb.append("Подсветка : RGB\n");
        return sb.toString();
    }
}

