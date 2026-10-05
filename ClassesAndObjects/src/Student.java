public class Student {
    String name;
    int age;
    int roll;
    int std;

    public Student(int std, int roll, int age, String name) {
        this.std = std;
        this.roll = roll;
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student Details : {Name = " + name + " ,Age = " + age
                + " ,Roll no = " + roll + " ,Std = " + std + "}";
    }

    public static void main(String[] args) {
        Student stu = new Student(6,12,10,"Ankit");
        System.out.println(stu);
    }
}
