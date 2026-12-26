// public class Stringpool {
//     public static void main(String[] args) {
//         String a = "java";
//         //String b = "java";
//         String b = new String("java");

//         System.out.println(a==b);
//         System.out.println(a.equals(b));

//         String name = "java";
//         name=name.concat(" programming");
//         System.out.println(name);
//     }
// }
import java.util.HashMap;
public class Stringpool{
    public static void main(String[] args) {
        HashMap<String, String> Student = new HashMap<>();
        Student.put("101", "sanjana");
        Student.put("102", "rahul");

        System.out.println(Student);
    }
}
