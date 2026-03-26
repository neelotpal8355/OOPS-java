// imporing bank after the topic inheritanece because we are going to use inheritance in bank package
// import java.util.*;
// import bank.bank.*;



//---------------------------Inheritance---------------------------
class Shape{
    String color;
    public void area(){
        System.out.println("display area");
    }
}
class Triangle extends Shape{
    public void area(int l ,int h){
        super.area();// to call parent class method otherswise it will call its own method only 
        System.out.println(0.5*l*h);
    }
}
//----------------------------Multilevel Inheritance---------------------------
class Equilateraltriangle extends Triangle{
    public void area(int l,int h){
        super.area(l,h);
    }
}
//----------------------------Hierarchical Inheritance---------------------------
class Circle extends Shape{
    public void area(int r){
        System.out.println(3.14*r*r);
    }
}
// ------ these all together is called Hybrid Inheritance---------------------------

public class Inheritanceandpackages {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        t1.color = "red";
        t1.area(10, 20);//after calling this method it will call its own area method and then parent class area method because of super keyword
        //otherwise it will call its own area method only and not parent class area method
        System.out.println(t1.color);
        Equilateraltriangle e1 = new Equilateraltriangle();
        e1.area(10, 40);

        //---- importing package example---------------------------
        // bank.Account a1 = new bank.Account();
        // a1.name = "leo";
        // System.out.println(a1.name);
        //by this way we can access the class of another package but we have to write the whole path of the class but if we import the package then we can directly access the class without writing the whole path
             
    }
}
