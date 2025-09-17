package Приложение_для_бухгалтерий;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class YearlyReport {
    List<Transaction> expenses = new ArrayList<>();
    List<Transaction> inCome = new ArrayList<>();
    public void isExpensesOrInCome() throws IOException {
        expenses.clear();
        inCome.clear();
        String filePath = "src/Приложение_для_бухгалтерий/files/y.2021" + ".csv";
        try (BufferedReader bf = new BufferedReader(new FileReader(filePath))) {
            String head = bf.readLine();
            while (bf.ready()) {
                String line = bf.readLine();
                String[] parts = line.split(",");
                Transaction transaction = new Transaction(
                        Integer.parseInt(parts[0]),
                        Integer.parseInt(parts[1]),
                        Boolean.parseBoolean(parts[2])
                );
                if (transaction.is_expense) {
                    expenses.add(transaction);
                } else {
                    inCome.add(transaction);
                }
            }
        }catch (FileNotFoundException e) {
        }
    }
    public int getIncomeForMonth(int month) {
        return inCome.stream()
                .filter(t -> t.monthNum == month)
                .mapToInt(t -> t.amount)
                .sum();
    }

    public int getExpenseForMonth(int month) {
        return expenses.stream()
                .filter(t -> t.monthNum == month)
                .mapToInt(t -> t.amount)
                .sum();
    }

}
