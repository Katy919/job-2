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

    }
}