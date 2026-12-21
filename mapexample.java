import java.util.HashMap;
import java.util.Map;

public class mapexample {
    public static void main(String[] args) {
        Map<String, Integer> studentMarks = new HashMap<>();
        // put(x)
        studentMarks.put("Alice", 100);
        studentMarks.put("Ram", 80);
        // get(x)
        System.out.println(studentMarks.get("Alice"));
        System.out.println(studentMarks.get("Ram"));

        studentMarks.containsKey("Ram"); // true
        studentMarks.containsKey(100); // true

        studentMarks.remove("Ram");

        studentMarks.keySet();
        studentMarks.values();
        studentMarks.entrySet();
    }
}