import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileReaderExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the name of the file : ");
        String fileName  = sc.next();

        try(FileReader reader = new FileReader(fileName)) {
            int ch;
            while ((ch = reader.read()) != -1){
                System.out.print((char) ch);
            }
            System.out.println("\n file read successfully.");
        } catch (FileNotFoundException e){
            System.out.printf("%s file not found.",fileName);
        }
        catch (IOException e){
            System.out.printf(e.getMessage());
        }
    }
}
