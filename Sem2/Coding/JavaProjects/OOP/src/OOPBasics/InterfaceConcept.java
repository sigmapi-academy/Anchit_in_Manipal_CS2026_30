package OOPBasics;

interface Flyable{
    void fly();
}
interface Swimmable{
    void swim();
}

class Duck implements Flyable, Swimmable{
    public void fly(){
        System.out.println("Duck Flying");
    }
    public void swim(){
        System.out.println("Duck swimming");
    }
}
public class InterfaceConcept {
    public static void main(String[] args) {
        Duck d = new Duck();
        d.fly();
        d.swim();
    }
}
