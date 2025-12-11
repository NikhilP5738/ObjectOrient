//TIP To <b>Run</b> code, press <shortcut actonId="RuSn"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Student {
    String name;
    int grade;
    String role;
    public Student(String name, int grade, String role) {
        this.name = name;
        this.grade = grade;
        this.role = role;
    }
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Role: " + role);
    }
    public void promoteRole(String newRole) {
        System.out.println("New role: " + newRole);
        this.role = newRole;
    }
    public static void main(String[] args) {
        Student s1 = new Student("Jack", 9, "Member");
        s1.displayInfo();
        s1.promoteRole("Treasurer");
        s1.displayInfo();
    }
}