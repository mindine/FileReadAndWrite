import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the you want to write to file: \n");
        String stringToWrite = input.nextLine();

        System.out.print("Enter the file name: ");
        String fileName = input.nextLine();

        FileWriting fileWriting = new FileWriting(stringToWrite, fileName);
        fileWriting.writeToFile();
        System.out.println("File written Successfully!");

        FileReading fileReader = new FileReading(fileName);
        fileReader.readFile();
        System.out.println("File Ready Successfully!");
    }
}
