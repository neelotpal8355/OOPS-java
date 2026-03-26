package bank;
// these things are also known as the encapsulation in java because we are encapsulating the data of the class and providing access to it through getter and setter methods
//define encapsulation : Encapsulation is a fundamental object-oriented programming concept that involves bundling data (variables) and methods (functions) that operate on the data into a single unit, known as a class. It also restricts direct access to some of the object's components, which is a means of preventing unintended interference and misuse of the data. This is typically achieved through the use of access modifiers (private, protected, public) and getter/setter methods to control how the data is accessed and modified. Encapsulation helps to improve code maintainability, flexibility, and security by hiding the internal implementation details of a class and exposing only what is necessary for the outside world to interact with it.
//define data hiding : Data hiding is a principle of object-oriented programming that restricts access to certain details of an object's data and implementation. It is achieved through the use of access modifiers (such as private, protected, and public) to control the visibility of class members (variables and methods). By hiding the internal state of an object and only exposing a controlled interface (through public methods), data hiding helps to protect the integrity of the data, prevent unauthorized access, and reduce the likelihood of unintended side effects from external code. This promotes encapsulation and enhances the security and maintainability of the code. 
// access modifiers are used to set the access level of the class, variable, method and constructor

class Account{
    String no;// default access modifier can be accessed in the same package only
    public String name;// public access modifier can be accessed in the same package and also in another package
    protected String email;// protected access modifier can be accessed in the same package and also in the child class of another package
    private String password;// private access modifier can be accessed in the same class only

    //getter and setter for private variable password

    public String getPassword() {
        setPassword("defaultPassword");// we can set the default password if the user does not set the password
        return password;
    }
    public void setPassword(String pass) {
        this.password = pass;
    }

}
public class bankandaccessmodifiers {
    public static void main(String args[]){
        Account account = new Account();
        account.no = "1234567890";
        account.name = "leo";
        account.email = "leo@example.com";
        // account.password = "password123"; // this will give an error because password is private and can be accessed in the same class only
        account.setPassword("password123");// we can set the password using setter method
        System.out.println("Account No: " + account.no);
        System.out.println("Account Name: " + account.name);
        System.out.println("Account Email: " + account.email);
        System.out.println("Account Password: " + account.getPassword());// we can get the password using getter method
    }
    
}
