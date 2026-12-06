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
        totalRevenue += finalPrice;
        totalSubscribersCount++;

        String message = String.format("Оплата принята. Тариф %s, к оплате: %.2f руб. Спасибо, %s!",
                plan.getTariffName(), finalPrice, plan.getOwnerName());
        notificationService.sendNotification(message, contact);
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
        smsOperator.processPayment(userPlan, "+7999100245", userPrice);
        System.out.println();

        TelecomOperator emailOperator = new TelecomOperator(new EmailNotification());
        CorporateTariffPlan corpPlan = new CorporateTariffPlan("ООО AAA", 400.0, "UNLIMITED", 5);
        double corpPrice = corpPlan.addRoaming(new RoamingPackage("Европа", 50.0)); // предупреждение
        emailOperator.processPayment(corpPlan, "officerAAA@mail.ru", corpPrice);

        printGlobalStats();
    }
}
