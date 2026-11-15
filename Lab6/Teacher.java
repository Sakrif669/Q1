import java.util.Arrays;

public class Teacher extends Person {

    private int numCourses;
    private String[] courses;
    private static final int MAXCOURSES = 10;

    public Teacher(String name, String address) {
        super(name, address);
        numCourses = 0;
        courses = new String[MAXCOURSES];
    }

    public boolean addCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                return false;
            }
        }

        if (numCourses < MAXCOURSES) {
            courses[numCourses] = course;
            numCourses++;
            return true;
        }

        return false;
    }

    public boolean removeCourse(String course) {
        int courseIndex = numCourses;

        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equals(course)) {
                courseIndex = i;
                break;
            }
        }

        if (courseIndex == numCourses) {
            return false;
        }

        for (int i = courseIndex; i < numCourses - 1; i++) {
            courses[i] = courses[i + 1];
        }

        numCourses--;
        courses[numCourses] = null;

        return true;
    }

    @Override
    public String toString() {
        return "Teacher[numCourses=" + numCourses +
               ", courses=" + Arrays.toString(courses) + "]";
    }
}
