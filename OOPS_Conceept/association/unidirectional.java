package OOPS_Conceept.association;

import java.util.*;

class Student {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Course {
    private String title;
    private List<Student> students;

    public Course(String title) {
        this.title = title;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }
}

// Usage in main
public class unidirectional {
    public static void main(String[] args) {
        Course course = new Course("Math");
        Student student = new Student("Alice");
        Student std= new Student("Alice");
        course.addStudent(student);  // Course knows about Student, but Student doesn't know about Course
        course.addStudent(std); 
    }
}

