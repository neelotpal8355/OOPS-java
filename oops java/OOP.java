

class Pen{
    String color;
    String type;

    void write()
    {
        System.out.println("writing something");
    }
    void printcolor()
    {
        System.out.println(color);
    }
}

class Student{
    String name;
    int age;

    void printinfo(){
        System.out.println(name);
        System.out.println(age);
    }
    // Student(){
    //     System.out.println("constructor is called");
    // }   
    // Student(String name ,int age){
    //     this.name = name;
    //     this.age = age;
    // }
    Student(){

    }
    Student (Student s){
        this.name = s.name;
        this.age = s.age;
    }
    
}
    class OOP {
    public static void main(String[] args) {
        
    Pen Pen1 = new Pen();
    Pen1.color = "Blue";
    Pen1.type = "gel";

    Pen Pen2 = new Pen();
    Pen2.color = "Black";
    Pen2.type = "dot";

    Pen1.printcolor();
    Pen2.printcolor();

    Student s1 = new Student();
    s1.name = "leo";
    s1.age = 20;


    // Student s1 = new Student ("lep",20);
    // s1.printinfo();

    Student s2 = new Student (s1);
    s2.printinfo();
    s1.printinfo();

    }
}
