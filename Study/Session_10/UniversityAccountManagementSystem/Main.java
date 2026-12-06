package Study.Session_10.UniversityAccountManagementSystem;

public class Main {
    public static void main(String args[]) {
        User admin = new Admin("admin", "admin123");
        User student = new Student("ivan", "abcde", "012345678");
        User teacher = new Teacher("petrov", "pass123", "petrov@tu-sofia.bg");
        User invalidStudent = new Student("maria", "abcde", "123");
        User invalidTeacher = new Teacher("georgiev", "abcde", "georgiev@tu-sofiaXbg");

        UserRegistry userRegistry = new UserRegistry();

        System.out.println(userRegistry.register(admin));
        System.out.println(userRegistry.register(student));
        System.out.println(userRegistry.register(teacher));
        System.out.println(userRegistry.register(invalidStudent));
        System.out.println(userRegistry.register(invalidTeacher));

        System.out.println(userRegistry.register(student));
        System.out.println(userRegistry.register(null));

        System.out.println(userRegistry.findUser("ivan").getUserType());
        System.out.println(userRegistry.findUser("Pesho"));

        System.out.println(userRegistry.login("petrov", "pass123").getUserType());
        System.out.println(userRegistry.login("petrov", "pass124"));
        System.out.println(userRegistry.login("petrova", "pass124"));
        System.out.println(userRegistry.login("petrov", null));

        System.out.println(userRegistry.findUser("ivan") == student);
    }
}
