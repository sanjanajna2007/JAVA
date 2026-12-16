class Student{
    String name;
    int usn;

    static String college = "AIET";

    Student(String name, int usn){
        this.name=name;
        this.usn=usn;

    }
    void display(){
        System.out.println(name);
        System.out.println(usn);
        System.out.println(college);
    }
}
public class staticses {
    public static void main(String[] args){
        Student s1 = new Student("sanju",101);
        Student s2 = new Student("hubby", 012);
        s1.display();
        s2.display();

    }



    

    
}
