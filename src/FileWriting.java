import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public record FileWriting(String stringToWrite, String fileName) {

    public void writeToFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(stringToWrite);
        }
    }
}
