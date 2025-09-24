public class Practicum {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setMoneyAmount(1000); // передайте в банкомат сумму на счету
        System.out.println("Количество денег на счету - " +  bankAccount.getMoneyAmount() + " р.");
        bankAccount.getMoneyAmount(); // вызовите метод вывода средств
        System.out.println("Количество денег на счету - " +  bankAccount.getMoneyAmount() + " р.");
    }
}

class BankAccount {
    private long moneyAmount;

    public long getMoneyAmount(){
        return moneyAmount;
    }

    public long setMoneyAmount(long newMoneyAmoumt){
        moneyAmount=newMoneyAmoumt;
        return moneyAmount;
    }
    // допишите код методов
    // используйте параметр newMoneyAmount для установки нового значения
}