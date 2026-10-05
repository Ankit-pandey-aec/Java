import java.util.Scanner;

public class MonthOfYear {
    public static void main(String[] args) {
        System.out.println("Welcome to the calender...\n");
        Scanner scan =  new Scanner(System.in);
        System.out.print("Enter a number for the month of the year (1-12): ");
        byte month = scan.nextByte();
        String monthName = switch (month){
                                            case 1 -> "January";
                                            case 2 -> "February";
                                            case 3 -> "March";
                                            case 4 -> "April";
                                            case 5 -> "May";
                                            case 6 -> "June";
                                            case 7 -> "July";
                                            case 8 -> "August";
                                            case 9 -> "September";
                                            case 10 -> "October";
                                            case 11 -> "November";
                                            case 12 -> "December";
                                            default -> "Invalid Input";
        };
        System.out.println("The month is : " + monthName);
    }
}
