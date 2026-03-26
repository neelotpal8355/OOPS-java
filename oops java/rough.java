class student {
    String name;
    static String college;
    void s1(){
        System.out.println(name);
        System.out.println(college);
    }
    static void s2(){
        // System.out.println(name);
        System.out.println(college);
    }

}
class a4 {
    public static void main(String ar[]){
        student s =  new student();
        s.name = "ram";
        student.college = "abc";
        s.s1();
        // s.s2();
        student.s2();


    }
}