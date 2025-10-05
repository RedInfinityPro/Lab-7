import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;

public class LedgerFile {
    private String filename;
    private PrintWriter writer;

    LedgerFile(String filename) {
        this.filename = filename;
    }

    public String getFilename() {
        return this.filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    } 

    public void open() {
        try {
            writer = new  PrintWriter(this.filename);
        } catch (FileNotFoundException e) {
            System.out.println("Could not open file" + filename);
        }
    }

    public void write(String output) throws IOException {
        if (writer == null) {
            throw new IOException("Output file not open: " + filename);
        }
        writer.println(output);
    } 

    public void close() {
        if (writer != null) {
            writer.close();
        }
    }
}
