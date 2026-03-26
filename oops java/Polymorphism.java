

class Student{
    String name;
    int age;

    void printinfo(){                            //eak hi naam ke kafi function
        System.out.println(name);                       // function overloading
        System.out.println(age);                        //bas parameters alag hote hai vo apne aap decide kar 
    }                                                   //leta hai ki konsa function call karna hai jitne parameter doge
    void printinfo(String name){
        System.out.println(name);
    }
    void printinfo(int age){
        System.out.println(age);
    }
    void printinfo(String name, int age){
        System.out.println(name+" "+age);
    }
    
}
class Polymorphism {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "leo";
        s1.age = 20;
        s1.printinfo();
        s1.printinfo(s1.name);
        s1.printinfo(s1.age);
        s1.printinfo(s1.name, s1.age);  
        
    }
}
