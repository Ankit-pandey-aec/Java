package challenges;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Countries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to our Map.\n");
        Map<String , String> map = new HashMap<>();
        map.put("India","New Delhi");
        map.put("America","Washington DC");
        map.put("England","London");
        map.put("Australia","Sydney");
        map.put("France","Paris");

        System.out.print("Please enter a country : ");
        String country = sc.next();

        if (map.containsKey(country)) {System.out.printf("The capital of %s is %s.",country,map.get(country));}
        else { System.out.println("Sorry we do not know about the capital"); }


    }
}
