package model;

public class RoamingPackage {

    private final String name;
    private double price;

    public RoamingPackage(String name, double price) {
        this.name = name;
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("[Система] Стоимость пакета не может быть отрицательной. Установлено 0.");
            this.price = 0;
        }
    }
}
