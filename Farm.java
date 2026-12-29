
import java.util.*;

class Student {
    int id;
    String name;
    int mark;

    Student(int ID, String Name, int m) {
        this.id = ID;
        this.name = Name;
        this.mark = m;
    }
}

class StudentManager {

    ArrayList<Student> st = new ArrayList<>();

    void addStudents() {

        Student s1 = new Student(101, "Haritha", 95);
        Student s2 = new Student(102, "Hema", 85);
        Student s3 = new Student(103, "Harshii", 75);

        st.add(s1);
        st.add(s2);
        st.add(s3);
    }

    void display() {

        for(Student s : st) {
            System.out.println("Name: " + s.name);
            System.out.println("Id: " + s.id);
            System.out.println("Marks: " + s.mark);
            System.out.println("----------------");
        }
    }

    void displayTopStudents() {

        for(Student s : st) {
            if(s.mark > 80) {
                System.out.println(s.name + " - " + s.mark);
            }
        }
    }
}

class Farm {
    public static void main(String[] args) {

        StudentManager s = new StudentManager();

        s.addStudents();

        System.out.println("All Students:");
        s.display();

        System.out.println("Top Students:");
        s.displayTopStudents();
    }
}
