import java.util.ArrayList;

public class User {

    String username;
    String email;
    int age = 0;
    ArrayList<String> hobbies;

    public User() {
        this.username = "Guest";
        this.email = "Not Provided";
        this.age = 0;
    }

    public User(String username) {
        this.username = username;
        this.email = "Not Provided";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }


    public User(String username, String email, int age) {
        this.username = username;
        this.email = email;
        this.age = age;
        this.hobbies = new ArrayList<>();
    }

//    public User(User user) { // Shallow Copy Constructor
//        this.username = user.username;
//        this.email = user.email;
//        this.age = user.age;
//    }

    public User(User user) { // Deep Copy constructor
        this.username = new String(user.username);
        this.email = new String(user.email);
        this.age = user.age; // primitives are always copied by value
        this.hobbies = user.hobbies; // here will have the difference => if we change it in obe the other will see it
    }


    public void display() {
        System.out.println("Username: " + this.username);
        System.out.println("Email: " + this.email);
        System.out.println("Age: " + this.age);
        System.out.println("Hobbies: " + this.hobbies);
    }
}
