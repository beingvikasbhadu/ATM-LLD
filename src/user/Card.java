package user;

public class Card {
    String cardNumber;
    String pin;
    String cvv;
    BankAccount bankAccount;

    public Card(String cardNumber, String pin, String cvv, BankAccount bankAccount) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.cvv = cvv;
        this.bankAccount = bankAccount;
    }

    public void setPin(String newPin)
    {
        this.pin=newPin;
    }

    public Boolean verifyPin(String enteredPin)
    {
        return pin.equals(enteredPin);
    }

    public BankAccount getBankAccount()
    {
        return this.bankAccount;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCvv() {
        return cvv;
    }

    @Override
    public String toString() {
        return "Card{" +
                "cardNumber='" + cardNumber + '\'' +
                ", pin='" + pin + '\'' +
                ", cvv='" + cvv + '\'' +
                ", bankAccount=" + bankAccount +
                '}';
    }
}
