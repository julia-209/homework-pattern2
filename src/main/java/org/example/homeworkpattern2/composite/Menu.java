package org.example.homeworkpattern2.composite;

/* ---------- Композит: меню, содержащее другие компоненты ---------- */
class Menu implements MenuComponent {
    private final String name;
    private final java.util.List<MenuComponent> children = new java.util.ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void add(MenuComponent component) {
        children.add(component);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "📁 " + name);
        // Рекурсивно печатаем всех детей с увеличенным отступом
        for (MenuComponent child : children) {
            child.print(indent + "   ");
        }
    }

    @Override
    public int getCount() {
        // Суммируем количество пунктов всех детей
        int count = 0;
        for (MenuComponent child : children) {
            count += child.getCount();
        }
        return count;
    }
}