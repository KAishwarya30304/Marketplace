import java.util.Map;
import java.util.HashMap;

public class hashmap {
    public static void main(String[] args) {
        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(8, "Alex");
        hashMap.put(99, "Leandro");
        hashMap.put(2, "John");
        hashMap.put(9, "Andy");

        String name = hashMap.get(2);
        System.out.println("The name for key 2 is: " + name);
        System.out.println("HashMap: " + hashMap);
    }
}
