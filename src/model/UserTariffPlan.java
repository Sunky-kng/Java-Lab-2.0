package model;

public class UserTariffPlan extends TariffPlan {

    public UserTariffPlan(String ownerName, double basePrice) {
        super(ownerName, basePrice);
    }

    public UserTariffPlan(String ownerName, double basePrice, String tariffName) {
        super(ownerName, basePrice, tariffName);
    }

    @Override
    public double calculateFinalPrice() {
        return round(getBasePrice() * getTariffMultiplier());
    }
}
