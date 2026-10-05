import java.util.Arrays;
import java.util.Objects;

public class Course {
    static int maxCapacity;
    String courseName;
    int enrolledStudents;
    String[] listOfStudents = new String[maxCapacity];

    static {
        maxCapacity = 10;
    }

    Course(String courseName) {
        this.courseName = courseName;
    }
    static void setMaxCapacity(int capacity){
        maxCapacity = capacity;
    }
    void setEnrolledStudents(String studentName) {
       if (enrolledStudents<maxCapacity){
            listOfStudents[enrolledStudents] = studentName;
            enrolledStudents++;
        }
    }
    void unenrollStudents(String studentName){
        int i = 0;
        boolean isStudentFound = false;
        while (i < listOfStudents.length){
            if (Objects.equals(listOfStudents[i], studentName)){
              while (i < (listOfStudents.length - 1)){
                listOfStudents[i] = listOfStudents[i+1];
                i++;
              }
              listOfStudents[listOfStudents.length - 1] = null;
              isStudentFound = true;
              enrolledStudents--;
            }
            i++;
        } if(!isStudentFound){
            System.out.println("Invalid input no match");
        }
    }
    void getListOfStudents(){
        int i = 0;
        while (i < listOfStudents.length){
            System.out.print(listOfStudents[i] + " ");
            i++;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        Course.setMaxCapacity(5);
        Course java = new Course("Java");

        java.setEnrolledStudents("Ankit");
        java.setEnrolledStudents("Aniket");
        java.setEnrolledStudents("Amit");
        java.setEnrolledStudents("Anandita");
        java.setEnrolledStudents("Akshita");
        System.out.println(java.enrolledStudents);
        java.getListOfStudents();
        java.unenrollStudents("Akshita");
        java.getListOfStudents();
        java.unenrollStudents("Aniket");
        java.getListOfStudents();
        System.out.println(java.enrolledStudents);
        java.unenrollStudents("Aniket");
        java.unenrollStudents("Amit");
        java.getListOfStudents();

    }
}
