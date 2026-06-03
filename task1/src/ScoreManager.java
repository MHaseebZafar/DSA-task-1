import java.util.TreeMap;
import java.util.Map;

class ScoreManager {
    private TreeMap<String, Integer> students = new TreeMap<>();

    public void addOrUpdateScore(String name, int score) {
        students.put(name, score);
    }

    public void removeStudent(String name) {
        students.remove(name);
    }

    public Integer getScore(String name) {
        return students.get(name);
    }
    public void displayAllStudents() {
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public void displayStudentsInRange(String start, String end) {
        System.out.println(students.subMap(start, end));
    }
}