package user;

public class BankAccount {
    String bankName;
    Double balance;

    public BankAccount(String bankName, Double balance)
    {
        this.bankName=bankName;
        this.balance=balance;
    }

    public String getBankName() {
        return bankName;
    }

    public Double getBalance() {
        return balance;
    }

    public void depositMoney(Double amount)
    {
        this.balance+=amount;
    }
    public void withdrawMoney(Double amount){this.balance-=amount;}

    @Override
    public String toString() {
        return "BankAccount{" +
                "bankName='" + bankName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
