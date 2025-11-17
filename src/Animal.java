public class Animal {

    String name = "animal";
    boolean isAlive;

    Animal(){
        isAlive = true;
    }

    public void eat(){
        System.out.println(this.name + " is eating");
    }

    void speak(){};
}
