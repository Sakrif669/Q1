import java.util.Arrays;

public class Student extends Person {

    private int numCourses;
    private String[] courses;
    private int[] grades;
    private static final int MAXCOURSES = 10;

    public Student(String name, String address) {
        super(name, address);
        numCourses = 0;
        courses = new String[MAXCOURSES];
        grades = new int[MAXCOURSES];
    }

    public void addCourseGrade(String course, int grade) {
        if (numCourses < MAXCOURSES) {
            courses[numCourses] = course;
            grades[numCourses] = grade;
            numCourses++;
        }
    }

    public void printGrades() {
        System.out.println(this);

        for (int i = 0; i < numCourses; i++) {
            System.out.println("Course: " + courses[i] +
                    "\tGrade: " + grades[i]);
        }
    }

    public double getAverageGrade() {
        if (numCourses == 0) {
            return 0.0;
        }

        int sum = 0;

        for (int i = 0; i < numCourses; i++) {
            sum += grades[i];
        }

        return (double) sum / numCourses;
    }

    @Override
    public String toString() {
        return "Student[numCourses=" + numCourses +
               ", courses=" + Arrays.toString(courses) +
               ", grades=" + Arrays.toString(grades) + "]";
    }
}
