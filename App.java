
import java.io.IOException;

public class App {

    public static void main(String[] args) {
        double balance = 5000.00;
        DataFile file1 = new DataFile("input1.txt");
        DataFile file2 = new DataFile("input2.txt");
        LedgerFile ledger = new LedgerFile("accountLedger.txt");
        file1.open();
        file2.open();
        ledger.open();

        boolean file1End = false;
        boolean file2End = false;

        try {
            file1.read();
        } catch (IOException e) {
            file1End = true;
        }

        try {
            file2.read();
        } catch (IOException e) {
            file2End = true;
        }

        try {
            ledger.write(String.format("%d/%d/%d Starting Balance $%.2f",
                    file1.getMonth(), file1.getDay(), file1.getYear(), balance));

            while (!file1End || !file2End) {
                DataFile earliest;

                if (file1End) {
                    earliest = file2;
                } else if (file2End) {
                    earliest = file1;
                } else {
                    // Compare dates (year, then month, then day)
                    if (file1.getYear() < file2.getYear()
                            || (file1.getYear() == file2.getYear() && file1.getMonth() < file2.getMonth())
                            || (file1.getYear() == file2.getYear() && file1.getMonth() == file2.getMonth()
                            && file1.getDay() <= file2.getDay())) {
                        earliest = file1;
                    } else {
                        earliest = file2;
                    }
                }

                // Update balance based on transaction type
                if (earliest.getTransactionID() == 1) {
                    balance += earliest.getAmount();
                 }else if (earliest.getTransactionID() == 2) {
                    balance -= earliest.getAmount();
                 }else if (earliest.getTransactionID() == 3) {
                    balance += earliest.getAmount();
                }
                String type = "";
                switch (earliest.getTransactionID()) {
                    case 1 ->
                        type = "Deposit";
                    case 2 ->
                        type = "Deduction";
                    case 3 ->
                        type = "Credit";
                }

                ledger.write(String.format("%d/%d/%d %s $%.2f $%.2f",
                        earliest.getMonth(),
                        earliest.getDay(),
                        earliest.getYear(),
                        type,
                        earliest.getAmount(),
                        balance));

                // Advance the file we just used
                if (earliest == file1) {
                    try {
                        file1.read();
                    } catch (IOException e) {
                        file1End = true;
                    }
                } else {
                    try {
                        file2.read();
                    } catch (IOException e) {
                        file2End = true;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error writing to ledger file: " + e.getMessage());
        }

        // Close all files
        file1.close();
        file2.close();
        ledger.close();

        System.out.println("Ledger successfully created: accountLedger.txt");
    }
}