//define abstraction : Abstraction is a fundamental object-oriented programming concept that focuses on hiding the complex implementation details of a system and exposing only the essential features and functionalities to the user. It allows developers to create models or representations of real-world entities while abstracting away unnecessary details. In Java, abstraction can be achieved through abstract classes and interfaces, which provide a way to define common behaviors and properties without specifying the exact implementation. This promotes code reusability, modularity, and maintainability by allowing developers to work with high-level concepts rather than getting bogged down in low-level details.
abstract class animal{
    abstract void walk();//this tells that every subclass have the method of walk but the implementation of that method will be different for different subclasses because every animal walks in a different way so we cannot give the implementation of walk method in animal class because it is not known how every animal walks so we will give the implementation of walk method in the subclass and this is
    // this is an abstract method because it does not have a body and it is declared with the abstract keyword and it must be implemented by the subclass
    // we cannot create an object of an abstract class because it is incomplete and it is meant to be inherited by the subclass and it is used to achieve abstraction in java
    public void eat(){
        System.out.println("eats food");
    }
    animal(){
        System.out.println("you are creating an animal");
    }
}
class horse extends animal{
    //this is known as constructor chaning because the constructor of the parent class is called when the object of the child class is created and this is done by using the super keyword in the constructor of the child class and this is done to initialize the properties of the parent class in the child class and this is also known as constructor chaining because the constructor of the parent class is called when the object of the child class is created and this is done by using the super keyword in the constructor of the child class and this is done to initialize the properties of the parent class in the child class
    horse(){
        System.out.println("created a horse");
    }
    //on calling making the object horse output of this will be 
    // {you are creating an animal
    // created a horse}
    public void walk(){
        System.out.println("walks on 4 legs");
    }
}
class chicken extends animal{
    public void walk(){
        System.out.println("walks on 2 legs");
    }
}
public class abstraction {
    public static void main(String arg[]){
        horse h1 = new horse();
        h1.walk();
        chicken c1 = new chicken();
        c1.walk();
        c1.eat();
        //this  give run time error because we cannot create an object of an abstract class because it is incomplete and it is meant to be inherited by the subclass and it is used to achieve abstraction in java
        // animal a1 = new animal();
        // a1.walk(); 
        // // this will give an error because we cannot create an object of an abstract class because it is incomplete and it is meant to be inherited by the subclass and it is used to achieve abstraction in java

    }
    
}
// next is pureabstraction this is not the pure abstrction because it does not have any abstract method and it is not declared with the abstract keyword and it is not meant to be inherited by the subclass and it is not used to achieve abstraction in java
