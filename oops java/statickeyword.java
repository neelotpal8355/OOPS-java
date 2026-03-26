class Student{
    String name;//only excess after creting object of the class because it is not static and it is stored in the heap memory and it is specific to each object and it is initialized when the object is created and it can be accessed by using the object name and it is not shared by all the objects of the class and it is not initialized only once when the class is loaded and it can not be accessed by using the class name because it is not static and it is specific to each object and it is stored in the heap memory and it is initialized when the object is created and it can be accessed by using the object name and it is not shared by all the objects of the class and it is not initialized only once when the class is loaded
    static String school;// this is a static variable because it is shared by all the objects of the class and it is not specific to any object and it is not stored in the heap memory but it is stored in the method area and it is initialized only once when the class is loaded and it can be accessed by using the class name and it

    public static void changeSchool(String newSchool){
        school = newSchool;// we can change the value of static variable by using the class name because it is shared by all the objects of the class and it is not specific to any object and it is not stored in the heap memory but it is stored in the method area and it is initialized only once when the class is loaded and it can be accessed by using the class name and it
    }
}
public class statickeyword {
    public static void main(String args[]) {
        Student.school = "jss";// we can access the static variable by using the class name because it is shared by all the objects of the class and it is not specific to any object and it is not stored in the heap memory but it is stored in the method area and it is initialized only once when the class is loaded and it can be accessed by using the class name and it
        Student s1 = new Student();
        s1.name = "leo";// we can access the non static variable by using the object name because it is specific to each object and it is stored in the heap memory and it is initialized when the object is created and it can be accessed by using the object name and it is not shared by all the objects of the class and it is not initialized only once when the class is loaded
        System.out.println(Student.school);

    }
    
}
