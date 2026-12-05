
// package oops java;

//bundling data and methods together known as encapsulation
//it provide a secure layer 
//hides internal implentation of code and data in a class
//expose only necessary information to the external world
//Also known as data hiding 

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        setAge(age);                  // reuse validation
    }

    public String getName() { return name; }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age > 0 && age < 120) {
            this.age = age;
            System.out.println(age);
        } else {
            System.out.println("invalid age");
        }
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Person p = new Person("asif", 19);
        System.out.println(p.getName());   // 
        System.out.println(p.getAge());    // 19

        p.setAge(-5);  
       p.setAge(20);
                            // invalid age
        // p.age = -5;                     // compile error: age is private
    }
}