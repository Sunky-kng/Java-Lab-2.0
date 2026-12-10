import model.CorporateTariffPlan;
import model.RoamingPackage;
import model.TariffPlan;
import model.UserTariffPlan;
import service.NotificationService;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class TelecomOperator {

    private static int totalSubscribersCount = 0;
    private static double totalRevenue = 0;

    private final NotificationService notificationService;

    public TelecomOperator(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void processPayment(TariffPlan plan, String contact, double finalPrice) {
        // Если данные введены с ошибкой — оплату не учитываем
        if (!isDataValid(plan, contact, finalPrice)) {
            System.out.println("[ОТКЛОНЕНО] Данные абонента " + plan.getOwnerName()
                    + " введены с ошибкой. В статистику не включён.");
            return;
        }

        totalRevenue += finalPrice;
        totalSubscribersCount++;

        String message = String.format("Оплата принята. Тариф %s, к оплате: %.2f руб. Спасибо, %s!",
                plan.getTariffName(), finalPrice, plan.getOwnerName());
        notificationService.sendNotification(message, contact);
    }

    private boolean isDataValid(TariffPlan plan, String contact, double finalPrice) {
        String name = plan.getOwnerName();
        String tariff = plan.getTariffName();
        boolean knownTariff = tariff.equals("MICRO") || tariff.equals("MEDIUM") || tariff.equals("UNLIMITED");
        return name != null && !name.isBlank()
                && knownTariff
                && contact != null && !contact.isBlank()
                && finalPrice > 0;
    }

    public static int getTotalSubscribersCount() {
        return totalSubscribersCount;
    }

    public static double getTotalRevenue() {
        return Math.round(totalRevenue * 100.0) / 100.0;
    }

    public static void printGlobalStats() {
        System.out.println("      ГЛОБАЛЬНАЯ СТАТИСТИКА ОПЕРАТОРА СВЯЗИ");
        System.out.println("Всего абонентов подключено: " + getTotalSubscribersCount());
        System.out.println("Общая выручка: " + getTotalRevenue() + " руб.");

    }

    public static void main(String[] args) {

        TelecomOperator smsOperator = new TelecomOperator(new SmsNotification());
        UserTariffPlan userPlan = new UserTariffPlan("Алексей", 400.0, "MEDIUM");
        double userPrice = userPlan.addRoaming(new RoamingPackage("Европа", 50.0), 3);
        smsOperator.processPayment(userPlan, "+799917", userPrice);
        System.out.println();

        TelecomOperator emailOperator = new TelecomOperator(new EmailNotification());
        CorporateTariffPlan corpPlan = new CorporateTariffPlan("ООО SSS", 400.0, "UNLIMITED", 5);
        double corpPrice = corpPlan.addRoaming(new RoamingPackage("Европа", 50.0)); // предупреждение
        emailOperator.processPayment(corpPlan, "officeSSS.ru", corpPrice);
    }
}