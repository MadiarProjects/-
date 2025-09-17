package Приложение_для_бухгалтерий;

public class Transaction {
    String name;
    boolean is_expense;
    int quantity;
    int unitPrice;
    int amount;
    int monthNum;

    public Transaction(int monthNum, int amount, boolean is_expense) {
        this.monthNum =monthNum;
        this.is_expense = is_expense;
        this.amount = amount;
    }

    public Transaction(String name, boolean is_expense, int quantity, int unitPrice,int monthNum) {
        this.name = name;
        this.is_expense = is_expense;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.monthNum =monthNum;
    }


}