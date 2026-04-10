public class Animal {
    
    String name;
    int age;

   
    public Animal(String name, int age) {
        this.name = name;
        this.age  = age;
    }


    void eat() {
        System.out.println(name + " is eating");
    }

    void sleep() {
        System.out.println(name + " is sleeping");
    }

    void displayInfo() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }
}


class Dog extends Animal {

    String breed;

    Dog(String name, int age, String breed) {
        super(name, age);       
        this.breed = breed;
    }

    void bark() {
        System.out.println(name + " says: Woof!");
    }

    void displayInfo() {       
        super.displayInfo();   
        System.out.println("Breed: " + breed);
    }
    
}
public class Main {

    public static void main(String[] args) {
        Dog d = new Dog("Bruno", 3, "Labrador");
        System.out.println("=== Dog ===");
        d.displayInfo();       
        d.eat();               
        d.sleep();             
        d.bark();              

        System.out.println();

        
    }
}class Cat extends Animal {
    String color;

    Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    void meow() {
        System.out.println(name + " says: Meow!");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Color: " + color);
    }
}

class MainRunner {
    public static void main(String[] args) {
        Dog d = new Dog("Bruno", 3, "Labrador");
        System.out.println("=== Dog ===");
        d.displayInfo();
        d.eat();
        d.sleep();
        d.bark();

        System.out.println("\n=== Cat ===");
        Cat c = new Cat("Kitty", 2, "White");
        c.displayInfo();
        c.eat();
        c.sleep();
        c.meow();
    }
}
