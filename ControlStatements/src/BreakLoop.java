import java.util.Objects;
import java.util.Scanner;

public class BreakLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to College database.\n" +
                "Enter the name of students one by one and enter exit if you want to exit from database.\n");

        String[] studentsName = new String[120];
        int i;
        for ( i= 0; i < studentsName.length; i++){
            System.out.print("Enter the name of "+ (i+1) + " student : ");
            String input = scanner.next();
            if (Objects.equals(input, "exit")){
                break;
            }
            studentsName[i] = input;
        }

        System.out.println("The name of students you have entered are following : ");
        for (int j = 0; j < i ; j++ ){
            System.out.println(studentsName[j] + " ");
        }
    }
}
