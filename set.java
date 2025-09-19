import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class set {
    public static void main(String[] args) {

        List<Integer> integerList = new ArrayList<>();
        integerList.add(5);
        integerList.add(15);
        integerList.add(25);

        Set<Integer> integerSet = new HashSet<>(integerList);

        integerSet.add(10);
        integerSet.add(20);
        integerSet.add(30);
        integerSet.add(10);
        System.out.println("integer set is: " + integerSet);
    }
}
