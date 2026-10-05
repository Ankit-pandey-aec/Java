package in.kgcoding.LambdaAndStream.Challenge114;

public class Employee {
    private final String name;
    private final int salaryInLPA;

    public Employee(String name, int salary) {
        this.name = name;
        this.salaryInLPA = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salaryInLPA;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Employee{");
        sb.append("name='").append(name).append('\'');
        sb.append(", salaryInLPA=").append(salaryInLPA);
        sb.append('}');
        return sb.toString();
    }
}

