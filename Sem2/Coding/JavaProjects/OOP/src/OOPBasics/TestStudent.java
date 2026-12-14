package OOPBasics;

class Student {
    String name;
    int age;
    // Constructor: runs when an object is created
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    //Method(behavior)
    void introduce(){
        System.out.println("I am "+name+", "+ age+ " years old");
    }
}

public class TestStudent {

    public static void main(String[] args) {
        Student s1 = new Student("Anchit", 18);
        Student s2 = new Student("Aadit", 16);
        s1.introduce();
        s2.introduce();
    }
}