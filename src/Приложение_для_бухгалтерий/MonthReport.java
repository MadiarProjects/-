package Приложение_для_бухгалтерий;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MonthReport {
     List<Transaction> expenses = new ArrayList<>();
     List<Transaction> inCome = new ArrayList<>();

    public void isExpensesOrInCome() throws IOException {
        expenses.clear();
        inCome.clear();
        for (int i = 1; i <= 12; i++) {
            String month = i < 10 ? "0" + i : String.valueOf(i);
            String filePath = "src/Приложение_для_бухгалтерий/files/m.2021" + month + ".csv";
            try (BufferedReader bf = new BufferedReader(new FileReader(filePath))) {
                String head = bf.readLine();

                while (bf.ready()) {
                    String line = bf.readLine();
                    String[] parts = line.split(",");

                    Transaction transaction = new Transaction(
                            parts[0],
                            Boolean.parseBoolean(parts[1]),
                            Integer.parseInt(parts[2]),
                            Integer.parseInt(parts[3]),
                            i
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
    }
    public int getTotalIncomeForMonth(int month) {
        return inCome.stream()
                .filter(t -> t.monthNum == month)
                .mapToInt(t -> t.unitPrice * t.quantity)
                .sum();
    }

    public int getTotalExpenseForMonth(int month) {
        return expenses.stream()
                .filter(t -> t.monthNum == month)
                .mapToInt(t -> t.unitPrice * t.quantity)
                .sum();
    }

}