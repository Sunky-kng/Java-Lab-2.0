package model;

public abstract class TariffPlan {

    private static final double MICRO_MULTIPLIER = 1.0;      // +0%
    private static final double MEDIUM_MULTIPLIER = 1.5;     // +50%
    private static final double UNLIMITED_MULTIPLIER = 2.2;  // +120%

    private static final String DEFAULT_TARIFF = "MEDIUM";
    private static final double MIN_BASE_PRICE = 100.0;

    private final String ownerName;
    private final double basePrice;
    private final String tariffName;
    private RoamingPackage appliedRoaming = null;

    protected TariffPlan(String ownerName, double basePrice) {
        this(ownerName, basePrice, DEFAULT_TARIFF);
    }

    protected TariffPlan(String ownerName, double basePrice, String tariffName) {
        this.ownerName = ownerName;
        if (basePrice <= 0) {
            System.out.println("[Предупреждение] Базовая цена должна быть больше 0. Установлено "
                    + MIN_BASE_PRICE + " руб.");
            this.basePrice = MIN_BASE_PRICE;
        } else {
            this.basePrice = basePrice;
        }
        this.tariffName = tariffName.toUpperCase();
    }

    public abstract double calculateFinalPrice();

    protected double getTariffMultiplier() {
        return switch (tariffName) {
            case "MICRO" -> MICRO_MULTIPLIER;
            case "MEDIUM" -> MEDIUM_MULTIPLIER;
            case "UNLIMITED" -> UNLIMITED_MULTIPLIER;
            default -> {
                System.out.println("[ADMIN LOG] Неизвестный тариф '" + tariffName
                        + "' у абонента " + ownerName + ". Применен коэффициент MICRO.");
                yield MICRO_MULTIPLIER;
            }
        };
    }


    public double addRoaming(RoamingPackage roamingPackage) {
        if (roamingPackage == null) {
            System.out.println("[Предупреждение] Пакет роуминга не указан.");
            return calculateFinalPrice();
        }
        this.appliedRoaming = roamingPackage;
        return round(calculateFinalPrice() + roamingPackage.getPrice());
    }

    public double addRoaming(RoamingPackage roamingPackage, int days) {
        if (days <= 0) {
            System.out.println("[Предупреждение] Количество дней должно быть больше 0. Роуминг не подключен.");
            return calculateFinalPrice();
        }
        if (roamingPackage == null) {
            System.out.println("[Предупреждение] Пакет роуминга не указан.");
            return calculateFinalPrice();
        }
        this.appliedRoaming = roamingPackage;
        return round(calculateFinalPrice() + roamingPackage.getPrice() * days);
    }

    protected static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTariffName() {
        return tariffName;
    }

    public RoamingPackage getAppliedRoaming() {
        return appliedRoaming;
    }
}
