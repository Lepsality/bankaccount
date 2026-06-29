import java.time.LocalDateTime;

public class BankAccount {
    String ownerName;
    int balance;
    LocalDateTime openingDate;
    boolean isBlocked;

    BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isBlocked = false;
    }

    boolean deposit(int amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    boolean transfer(BankAccount otherAccount, int amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        otherAccount.balance += amount;
        return true;
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Иван");
        BankAccount acc2 = new BankAccount("Мария");

        System.out.println("Пополнение 500: " + acc1.deposit(500));
        System.out.println("Пополнение 0: " + acc1.deposit(0));

        System.out.println("Снятие 200: " + acc1.withdraw(200));
        System.out.println("Снятие 400: " + acc1.withdraw(400));

        System.out.println("Перевод 100: " + acc1.transfer(acc2, 100));
        System.out.println("Перевод 300: " + acc1.transfer(acc2, 300));

        System.out.println("Баланс acc1: " + acc1.balance);
        System.out.println("Баланс acc2: " + acc2.balance);
    }
}