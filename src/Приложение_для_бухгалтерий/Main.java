package Приложение_для_бухгалтерий;


public class Main {
    public static void main(String[] args) {
        Manager.monthReport = new MonthReport();
        Manager.yearlyReport = new YearlyReport();

        Manager manager = new Manager();
        manager.Menu();
    }
}


