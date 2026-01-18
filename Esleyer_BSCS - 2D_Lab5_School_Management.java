import java.util.ArrayList;

public class TeacherStudentAssignment {
    public static void main(String[] args) {

        // 1. Displaying Student Information
        System.out.println("1. Displaying Student Information");
        Student s1 = new Student("Justine Tyrone D. Esleyer", 20, "Male", "202411504");
        s1.displayStudent();
        System.out.println();

        // 2. Displaying Teacher Information
        System.out.println("2. Displaying Teacher Information");
        Teacher t1 = new Teacher("Sir Paulo", 25, "Male", "BS Computer Science");

        // Creating Course objects (now showing degree programs)
        Course c1 = new Course("BSCS", "Bachelor of Science in Computer Science");
        Course c2 = new Course("BSIT", "Bachelor of Science in Information Technology");
        Course c3 = new Course("BSCE", "Bachelor of Science in Computer Engineering");

        // Add courses handled by the teacher
        t1.addCourse(c1);
        t1.addCourse(c2);
        t1.addCourse(c3);

        t1.displayTeacher();
        System.out.println();

        // 3. Displaying the Course
        System.out.println("3. Displaying the Course");
        c1.displayCourse();
    }
}

// Base class
class Person {
    String name;
    int age;
    String gender;

    Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}

// Student class inherits from Person
class Student extends Person {
    String studentId;

    Student(String name, int age, String gender, String studentId) {
        super(name, age, gender);
        this.studentId = studentId;
    }

    void displayStudent() {
        System.out.println("--- Student Information ---");
        displayInfo();
        System.out.println("Student ID: " + studentId);
    }
}

// Course class
class Course {
    String courseCode;
    String courseName;

    Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    void displayCourse() {
        System.out.println(courseCode + " - " + courseName);
    }
}

// Teacher class inherits from Person and aggregates Courses
class Teacher extends Person {
    String department;
    ArrayList<Course> courses = new ArrayList<Course>();

    Teacher(String name, int age, String gender, String department) {
        super(name, age, gender);
        this.department = department;
    }

    void addCourse(Course c) {
        courses.add(c);
    }

    void displayTeacher() {
        System.out.println("--- Teacher Information ---");
        displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Courses Handled:");
        for (Course c : courses) {
            System.out.println(c.courseCode + " - " + c.courseName);
        }
    }
}
