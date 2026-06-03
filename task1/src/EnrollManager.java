import java.util.*;

class EnrollManager {
    private TreeMap<String, TreeSet<String>> courses = new TreeMap<>();

    public void addStudentToCourse(String course, String studentName) {
        courses.putIfAbsent(course, new TreeSet<>());
        courses.get(course).add(studentName);
    }

    public void removeStudentFromCourse(String course, String studentName) {
        if (courses.containsKey(course)) {
            courses.get(course).remove(studentName);
        }
    }

    public boolean isStudentEnrolled(String course, String studentName) {
        return courses.containsKey(course) &&
                courses.get(course).contains(studentName);
    }

    public void displayCourseRoster(String course) {
        if (courses.containsKey(course)) {
            System.out.println(courses.get(course));
        }
    }
}