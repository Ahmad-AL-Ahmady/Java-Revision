public class Dog extends Animal{
    String name = "dog";

    @Override
    public void eat(){
        System.out.println(this.name + " is eating!");
    }

    @Override
    void speak(){
        System.out.println("The dog goes *woof*!");
    }
}
