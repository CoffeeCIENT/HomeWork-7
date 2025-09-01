//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int firstFriday = 2;
        for (int day = 1; day <= 31; day++) {
            if (day == firstFriday) {
                System.out.println("Сегодня пятница, " + firstFriday + "-е число. Необходимо подготовить отчет.");
                firstFriday = firstFriday + 7;
            }
        }

        int completedDistance = 0;
        int unCompletedDistance = 42_195;
        do {
            if (unCompletedDistance <= 195) {
                System.out.println("Вы почти у финиша!");
                break;
            }
            completedDistance = completedDistance + 500;
            unCompletedDistance = unCompletedDistance - 500;
            System.out.println("Держитесь! Осталось " + unCompletedDistance + " метров.");
        }
        while (completedDistance <= 42_195);

        int forUnCompletedDistance = 42_195;
        for (int forCompletedDistance = 0; forCompletedDistance <= 42_195; forCompletedDistance = forCompletedDistance + 500) {
            if (forUnCompletedDistance <= 195) {
                System.out.println("Вы почти у финиша!");
                break;
            }
            forUnCompletedDistance = forUnCompletedDistance - 500;
            System.out.println("Держитесь! Осталось " + forUnCompletedDistance + " метров.");
        }

        int aDay = 1;
        int sumMoney = 500;
        while (sumMoney >= 100) {
            if (aDay % 5 == 0) {
                aDay++;
                continue;
            }
            sumMoney = sumMoney - 100;
            if (sumMoney >= 100) {
                aDay++;
            }
        }
        System.out.println("Бюджета хватит на " + aDay + " дней.");

        int bDay = 1;
        for (int bSumMoney = 500; bSumMoney >= 100; ) {
            if (bDay % 5 == 0) {
                bDay++;
                continue;
            }
            bSumMoney = bSumMoney - 100;
            if (bSumMoney >= 100) {
                bDay++;
            }
        }
        System.out.println("Бюджета хватит на " + bDay + " дней.");

        int month = 1;
        double total = 0;
        while (total >= 0) {
            if (month % 6 == 0) {
                total = total + ((total * 7) / 100);
            }
            total = total + 15_000;
            System.out.println(month + "-й месяц. Текущая сумма: " + String.format("%.2f", total));
            month++;
            if (total >= 12_000_000) {
                break;
            }
        }

        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            if (overheats == 3) {
                System.out.println("Количество перегревов достигло максимума (" + overheats + "), совершенно досрочное завершение зарядки.");
                break;
            }
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                minute = minute + 2;
                continue;
            }
            charge = charge + 2;
        }
        System.out.println("Время зарядки составило " + minute + " минут. Текущий заряд " + charge + "%.");
    }
}