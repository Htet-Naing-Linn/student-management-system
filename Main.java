import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Student student1 = new Student();
        student1.setId(1);
        student1.setName("Rin");
        student1.setAge(21);
        student1.setEmail("rin@example.com");

        Student student2 = new Student();
        student2.setId(2);
        student2.setName("Sai");
        student2.setAge(23);
        student2.setEmail("sai@example.com");

        Student student3 = new Student();
        student3.setId(3);
        
        student3.setName("Sofia");
        student3.setAge(20);
        student3.setEmail("sofia123@gmail.com");

        students.add(student1);
        students.add(student2);
        students.add(student3);


        for (Student student : students) {
            student.DisplayInfo();
            System.out.println("----------------");
        }

    }

}
