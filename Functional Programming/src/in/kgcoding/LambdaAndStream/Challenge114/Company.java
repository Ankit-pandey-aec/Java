package in.kgcoding.LambdaAndStream.Challenge114;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Company {
    public static void main(String[] args) {
        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee("Ankit",24));
        empList.add(new Employee("Aniket",12));
        empList.add(new Employee("Anahita",18));
        empList.add(new Employee("Takeshi",10));

        List<Employee> sortedList = empList.stream()
                .sorted((epy1 , epy2) -> epy2.getSalary() - epy1.getSalary())
                .toList();
        System.out.printf("Unsorted list %s\n", empList);
        System.out.printf("Sorted list %s\n", sortedList);
    }
}
