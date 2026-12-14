package OOPBasics;
class Animal{
    protected String name;

    public Animal(String name) {
        this.name = name;
    }
    
    void eat(){
        System.out.println(name + " is eating");
    }
}

class Dog extends Animal{

    public Dog(String name) {
        super(name); // Calls the parent constructor.
    } 
    
    void bark(){
        System.out.println(name + " says woof");
    }
}
public class TestInheritance {
    public static void main(String[] args) {
        Dog d = new Dog("Nemo");
        d.eat(); //inherited
        d.bark(); //its own
    }
}

class Calculator{
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b + c;
    }
    double add(double a, double b){
        return a + b;
    }
}