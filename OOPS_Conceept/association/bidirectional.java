package OOPS_Conceept.association;
import java.util.*;

class Teacher {
    private String name;
    private List<Course> courses;

    public Teacher(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }
   
}

class Course {
    private String title;
    private Teacher teacher;

    public Course(String title) {
        this.title = title;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
        teacher.addCourse(this);
    }
    
}

// Usage in main
public class bidirectional {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Mr. Smith");
        Course course = new Course("Science");
        course.setTeacher(teacher);  // Both Course and Teacher know about each other
    }
}

