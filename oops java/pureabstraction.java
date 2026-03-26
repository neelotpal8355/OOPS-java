interface animal{
    int eye = 2;//this can not be changed because it is final by default and it is static by default and it is public by default and it is abstract by default and it is meant to be implemented by the subclass and it is used to achieve abstraction in java
    void walk();
    //here we can not write the abstract eat method because in interface we cannot have any method with body and all the methods in interface are abstract by default and we cannot have any constructor in interface because it is not a class and it is not meant to be inherited by the subclass and it is not used to achieve abstraction in java
    //that will show error
}
interface herbivore{
    void eatgrass();
}
//here use implements keyword to implement the interface because it is not a class and it is not meant to be inherited by the subclass and it is not used to achieve abstraction in java
class horse implements animal,herbivore//its known as multiple inheritance only done by interfaces
{
    public void walk(){
        System.out.println("walks on 4 legs");
    }
    public void eatgrass(){
        System.out.println("eats grass");
    }
}
public class pureabstraction {
    public static void main(String arg[]){
        horse h1 = new horse();
        h1.walk();
    }
}
