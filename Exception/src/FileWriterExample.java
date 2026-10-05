import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriterExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the content to be written in the file : ");
        String filename = "C:\\LearnJava\\Java.txt";

        String message = sc.nextLine();

        try(FileWriter writer = new FileWriter(filename,true)) {
            writer.write(message);
            writer.flush();
            System.out.println("Writer operation successful");
        } catch (IOException e){
            System.out.printf("%s ,exception occurred" ,e.getMessage());
        }


    }
}
