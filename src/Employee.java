public class Employee extends Person {

    int salary;

    public Employee(String first, String last, int salary) {
        super(first, last);
        this.salary = salary;
    }

    @Override
    public void showName() {
        super.showName();
        System.out.println(this.first+"'s Salary is: " + this.salary);
    }
}
