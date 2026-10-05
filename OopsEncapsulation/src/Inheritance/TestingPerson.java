package Inheritance;


public class TestingPerson {
    public static void main(String[] args) {
      Person per1 = new Person("Ankit",21);
      Person per2 = new Person("Ankit",21);
      if (per1.equals(per2)){
          System.out.println("Equal");
      } else {
          System.out.println("Not Equal");
      }
        System.out.println(per1.hashCode());
        System.out.println(per2.hashCode());
        ArrayOperations.Statistics stat = new ArrayOperations.Statistics();
        stat.mean();
        stat.median();

    }
}
