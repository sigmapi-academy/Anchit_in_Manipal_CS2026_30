package OOPBasics;

abstract class Employee{
    protected String name;

    public Employee(String name) {
        this.name = name;
    }
    
    abstract double salary();  //no body: child must implement

    void printSlip(){ //shared code
        System.out.println(name + " earns \u20b9" + salary());
    }
}

class Developer extends Employee{

    public Developer(String name) {
        super(name);
    }
    @Override
    double salary(){
        return 100000;
    }
}
public class Employees {
    public static void main(String[] args) {
        Developer d = new Developer("Anchit");
        d.printSlip();
    }
}
