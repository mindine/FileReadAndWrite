import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class FileReading {
    private String fileName;
    public FileReading(String fileName) {
        this.fileName = fileName;
    }

    public ArrayList<String> readFile() throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader fileReader = new BufferedReader((new FileReader(fileName)))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    public void displayFile() throws IOException {
        for (String line : readFile()) {
            System.out.println(line);
        }
    }

    public String getFileName() {
        return fileName;
    }
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}
