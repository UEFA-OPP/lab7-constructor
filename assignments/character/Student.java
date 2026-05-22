public class Student {
    private String name;
    private int age;

    public Student() {
        this.name = "";
        this.age = 0;
    }

    public Student(String name) {
        this(name, 0);
    }

    public Student(String name, int age) {
        this.name = name == null ? "" : name;
        this.age = clampAge(age);
    }

    private static int clampAge(int age) {
        if (age < 0) {
            return 0;
        }
        if (age > 120) {
            return 120;
        }
        return age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}