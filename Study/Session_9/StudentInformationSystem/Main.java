package Study.Session_9.StudentInformationSystem;

public class Main {
    public static void main(String[] args) {
        Student student_1 = new Student("123456789", "Ivan");
        Student student_2 = new Student("123456789", "Petar");
        StudentRegistry studentRegistry = new StudentRegistry();

        System.out.println(studentRegistry.addStudent(student_1));
        System.out.println(studentRegistry.addStudent(student_2));

        System.out.println(studentRegistry.findStudent("123456789").getName());
        System.out.println(studentRegistry.addGrade("123456789", new Grade("Java", 3, 6)));
        System.out.println(student_1.getGrades().size());
        System.out.println(studentRegistry.addGrade("123456788", new Grade("DSA", 2, 4)));

    }
}
