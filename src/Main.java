//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int balance = 100; // начальный счёт
        int amount = 1100; // сумма пополнения

        int bonus;
        if (amount > 1000) {
            bonus = amount / 100;
        } else {
            bonus = 0;
        }

        int finalBalance = balance + amount + bonus;

        System.out.println("Бонусные рубли: " + bonus);
        System.out.println("Итоговый счёт: " + finalBalance);
    }
}