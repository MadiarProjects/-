package Приложение_для_бухгалтерий;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Manager {
    static MonthReport monthReport;
    static YearlyReport yearlyReport;

    public void Menu() {
        Scanner scanner = new Scanner(System.in);
        int operation;

        do {
            System.out.println("1. Считать все месячные отчёты\n" +
                    "2. Считать годовой отчёт\n" +
                    "3. Сверить отчёты\n" +
                    "4. Вывести информацию обо всех месячных отчётах\n" +
                    "5. Вывести информацию о годовом отчёте\n" +
                    "0. Выход\n");
            System.out.print("Какую операцию выполнить: ");
            operation = scanner.nextInt();

            switch (operation) {
                case 1:
                    try {
                        monthReport.isExpensesOrInCome();
                        System.out.println("Все месяцы успешно были прочитаны!\n");
                    } catch (IOException e) {
                        System.err.println("Ошибка при чтении месячных отчётов: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        yearlyReport.isExpensesOrInCome();
                        System.out.println("Годовой отчет был успешно прочитан!\n");
                    } catch (IOException e) {
                        System.err.println("Ошибка при чтении годового отчёта: " + e.getMessage());
                    }
                    break;
                case 3:
                    verifyTheReports();
                    break;
                case 4:
                    printMonthlyReportsInfo();
                    break;
                case 5:
                    printYearlyReportInfo();
                    break;

                case 0:
                    System.out.println("Выход из программы.");
                    break;

                default:
                    System.out.println("Неверная команда Попробуйте снова.");
            }

        } while (operation != 0);
    }

    // Метод сверки отчетов
    public void verifyTheReports() {
        if (monthReport.expenses.isEmpty() || yearlyReport.expenses.isEmpty()) {
            System.out.println("Сначала нужно считать месячные и годовой отчёты (пункты 1 и 2).");
            return;
        }

        boolean mismatchFound = false;
        for (int month = 1; month <= 12; month++) {
            int monthlyIncome = monthReport.getTotalIncomeForMonth(month);
            int monthlyExpense = monthReport.getTotalExpenseForMonth(month);
            int yearlyIncome = yearlyReport.getIncomeForMonth(month);
            int yearlyExpense = yearlyReport.getExpenseForMonth(month);

            if (monthlyIncome != yearlyIncome) {
                System.out.println("Несовпадение доходов за месяц " + month +
                        ": годовой = " + yearlyIncome + ", месячный = " + monthlyIncome);
                mismatchFound = true;
            }
            if (monthlyExpense != yearlyExpense) {
                System.out.println("Несовпадение расходов за месяц " + month +
                        ": годовой = " + yearlyExpense + ", месячный = " + monthlyExpense);
                mismatchFound = true;
            }
        }

        if (!mismatchFound) {
            System.out.println("Все отчёты совпадают!");
        }
    }

    // Метод вывода месячные отсчёты

    public void printMonthlyReportsInfo() {
        if (monthReport.expenses.isEmpty() ) {
            System.out.println("Сначала нужно считать месячные отчёты (пункт 1).");
            return;
        }
        for (int month = 1; month <= 12; month++) {
            int finalMonth = month;
            List<Transaction> expensesForMonth = monthReport.expenses.stream()
                    .filter(t -> t.monthNum == finalMonth)
                    .toList();

            List<Transaction> incomeForMonth = monthReport.inCome.stream()
                    .filter(t -> t.monthNum == finalMonth)
                    .toList();

            if (expensesForMonth.isEmpty() && incomeForMonth.isEmpty()) {
                continue;
            }

            Transaction maxIncome = incomeForMonth.stream()
                    .max((t1, t2) -> Integer.compare(t1.unitPrice * t1.quantity, t2.unitPrice * t2.quantity))
                    .orElse(null);

            Transaction maxExpense = expensesForMonth.stream()
                    .max((t1, t2) -> Integer.compare(t1.unitPrice * t1.quantity, t2.unitPrice * t2.quantity))
                    .orElse(null);

            System.out.println(monthNames[month - 1]);

            if (maxIncome != null) {
                System.out.printf("Самый прибыльный товар: %s (%d)%n",
                        maxIncome.name, maxIncome.unitPrice * maxIncome.quantity);
            } else {
                System.out.println("Самый прибыльный товар: отсутствует");
            }

            if (maxExpense != null) {
                System.out.printf("Самая большая трата: %s (%d)%n%n",
                        maxExpense.name, maxExpense.unitPrice * maxExpense.quantity);
            } else {
                System.out.println("Самая большая трата: отсутствует\n");
            }
        }
    }


    // Метод вывода  годовой отчёт
    String[] monthNames = {
            "Январь", "Февраль", "Март", "Апрель", "Май", "Июнь",
            "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"
    };

    public void printYearlyReportInfo() {
        if (yearlyReport == null) {
            System.out.println("Сначала нужно считать годовой отчёт (пункт 2).");
            return;
        }

        System.out.println("Прибыли за год:");

        int totalIncome = 0;
        int totalExpense = 0;
        int monthsCount = 0;

        for (int month = 1; month <= 12; month++) {
            int income = yearlyReport.getIncomeForMonth(month);
            int expense = yearlyReport.getExpenseForMonth(month);

            if (income == 0 && expense == 0) {
                continue;
            }

            System.out.printf("%s: %d%n", monthNames[month - 1], income);

            totalIncome += income;
            totalExpense += expense;
            monthsCount++;
        }

        if (monthsCount == 0) {
            System.out.println("Нет данных для подсчёта средних значений.");
            return;
        }

        System.out.printf("Средний расход за год: %d%n", totalExpense / monthsCount);
        System.out.printf("Средний доход за год: %d%n", totalIncome / monthsCount);
    }

}