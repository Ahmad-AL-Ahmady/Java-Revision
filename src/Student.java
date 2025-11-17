public class Student extends Person {

//    String name = "Batman";
//    int age;
//    double gpa;
//    boolean isEnrolled = false;
//
//    public Student(String name, int age, double gpa, boolean isEnrolled) {
//        this.name = name;
//        this.age = age;
//        this.gpa = gpa;
//        this.isEnrolled = isEnrolled;
//    }
//
//    public Student(String name, int age, double gpa) { // overloaded Constructor
//        this.name = name;
//        this.age = age;
//        this.gpa = gpa;
//    }
    //    @Override
//    public String toString() {
//        return "Student{" +
//                "isEnrolled=" + isEnrolled +
//                ", name='" + name + '\'' +
//                ", age=" + age +
//                ", gpa=" + gpa +
//                '}';
//    }
    double gpa;

    Student(String firstName, String lastName, double gpa) {
        super(firstName, lastName);
        this.gpa = gpa;
    }

    @Override
    public void showName() {
        super.showName();
        System.out.println(this.first + "'s GPA: " + gpa);
    }
}
