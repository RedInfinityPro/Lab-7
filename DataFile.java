import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class DataFile {
    private String filename;
    private Scanner input;
    private int TransactionID;
    private int month;
    private int day;
    private int year;
    private double amount;

    DataFile(String filename) {
        this.filename = filename;
    }

    public String getFilename() {
        return this.filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public int getTransactionID() {
        return this.TransactionID;
    }

    public int getMonth() {
        return this.month;
    }

    public int getDay() {
        return day;
    }

    public int getYear() {
        return this.year;
    }

    public double getAmount() {
        return this.amount;
    }

    public void open() {
        try {
            input = new Scanner(new File(filename));
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void read() throws IOException {
        if (input == null) {
            throw new IOException("File not open for reading: " + filename); 
        }

        if (!input.hasNextLine()) {
            throw new IOException("End of file reach for: " + filename);
        }

        String line = input.nextLine().trim();
        String[] parts = line.split(",");
        if (parts.length != 5) {
            throw new IOException("Invalid record format in file: " + filename);
        }

        TransactionID = Integer.parseInt(parts[0].trim());
        month = Integer.parseInt(parts[1].trim());
        day = Integer.parseInt(parts[2].trim());
        year = Integer.parseInt(parts[3].trim());
        amount = Double.parseDouble(parts[4].trim());
    } 

    public void close() {
        if (input != null) {
            input.close();
        }
    }
}
