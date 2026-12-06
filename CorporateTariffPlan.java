package model;

/**
 * Корпоративный тариф (юридические лица).
 * Формула: (базовая цена x коэффициент тарифа) x количество SIM-карт сотрудников.
 * Пакеты роуминга корпоративным клиентам не подключаются.
 */
public class CorporateTariffPlan extends TariffPlan {

    private static final int MIN_LICENSES = 1;

    private final int activeLicensesCount;

    public CorporateTariffPlan(String ownerName, double basePrice, String tariffName, int activeLicensesCount) {
        super(ownerName, basePrice, tariffName);
        if (activeLicensesCount < MIN_LICENSES) {
            System.out.println("[Предупреждение] Количество лицензий не может быть меньше "
                    + MIN_LICENSES + ". Установлено " + MIN_LICENSES + ".");
            this.activeLicensesCount = MIN_LICENSES;
        } else {
            this.activeLicensesCount = activeLicensesCount;
        }
    }

    @Override
    public double calculateFinalPrice() {
        return TariffPlan.round(getBasePrice() * getTariffMultiplier() * activeLicensesCount);
    }

    @Override
    public double addRoaming(RoamingPackage roamingPackage) {
        System.out.println("[Предупреждение] Корпоративным клиентам роуминг не подключается.");
        return calculateFinalPrice();
    }

    @Override
    public double addRoaming(RoamingPackage roamingPackage, int days) {
        System.out.println("[Предупреждение] Корпоративным клиентам роуминг не подключается.");
        return calculateFinalPrice();
    }

    public int getActiveLicensesCount() {
        return activeLicensesCount;
    }
}
