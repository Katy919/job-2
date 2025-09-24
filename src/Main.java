public class Main {
    public static void main(String[] args) {
        int balans = 100;
        int bonusHundred = 1;
        int replenishment = 1100;

        int bonus;
        if (replenishment > 1000) {
            bonus = replenishment * bonusHundred / 100;
        } else {
            bonus = 0;

        }

        System.out.println("Количество бонусов:" + bonus);
        System.out.println("Общий баланс:" + (balans + replenishment + bonus));

        // Объявляете переменные для входных данных и
        // параметров программы: начального счёта,
        // суммы пополнения и тп

        // Условным оператором проверяете, превысила ли
        // сумма пополнения порог, и для этих двух разных
        // сценариев рассчитываете сумму бонуса и выводите
        // на экран.
    }
}