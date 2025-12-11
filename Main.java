//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.ArrayList;

public class Main {
    class Student {
        String name;
        int age;
        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }
        void displayInfo() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        }
    }
    class Club {
        String clubName;
        ArrayList<Student> students;
        Club(String clubName) {
            this.clubName = clubName;
            this.students = new ArrayList<>();
        }
        void AddStudent(Student student) {
           students.add(student);
        }
        void RemoveStudent(Student student) {
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).name.equals(student.name)) {
                    students.remove(i);
                    System.out.println(student.name + "Removed!");
                    return;

                }
            }
            System.out.println(students.size() + " not found!");
        }
        void listStudents() {
            System.out.println("Number of students: " + students.size());
            for (Student student : students) {
                student.displayInfo();
            }
        }
    }
    public static void main(String[] args) {
        Main m = new Main();
        Club mathematicsClub = m.new Club("Mathematics Club");
        Student s1 = m.new Student("Raahith", 18);
        Student s2 = m.new Student("Mithil", 19);
        Student s3 = m.new Student("Raj", 19);
        mathematicsClub.AddStudent(s1);
        mathematicsClub.AddStudent(s2);
        mathematicsClub.AddStudent(s3);
        mathematicsClub.listStudents();
        mathematicsClub.RemoveStudent(s1);
        mathematicsClub.listStudents();
    }
    }

