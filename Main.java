public class Main {
    public static void main(String[] args) {
        // Создаём два счёта
        BankAccount account1 = new BankAccount("Василий Раскульдяпкин");
        BankAccount account2 = new BankAccount("Фридрих Джомимиксул");

        // Пополнение
        System.out.println("Пополнение счёта 1 на 1000: " + account1.deposit(1000));
        System.out.println("Баланс счёта 1: " + account1.getBalance());

        // Снятие больше чем есть
        System.out.println("Снятие 1000 со счёта 1: " + account1.withdraw(1500));
        System.out.println("Баланс счёта 1: " + account1.getBalance());

        // Снятие
        System.out.println("Снятие 300 со счёта 1: " + account1.withdraw(300));
        System.out.println("Баланс счёта 1: " + account1.getBalance());

        // Перевод
        System.out.println("Перевод 200 со счёта 1 на счёт 2: " + account1.transfer(account2, 200));
        System.out.println("Баланс счёта 1: " + account1.getBalance());
        System.out.println("Баланс счёта 2: " + account2.getBalance());

        // Вывод информации о счетах
        System.out.println(account1);
        System.out.println(account2);

        // Сравнение счетов (не равны)
        System.out.println("Счета равны? " + account1.equals(account2));

        System.out.println("Снятие 300 со счёта 1: " + account1.withdraw(300));
        System.out.println("Баланс счёта 1: " + account1.getBalance());

        // Вывод информации о счетах
        System.out.println(account1);
        System.out.println(account2);

        // Сравнение счетов (равны)
        System.out.println("Счета равны? " + account1.equals(account2));
    }
}