import java.util.LinkedList;

public class
linkedlist {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<String>();

        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        System.out.println("First car: " + cars.get(0));
        cars.set(1, "Toyota");
        cars.remove(0);
        cars.clear();
        if (cars.isEmpty()) {
            System.out.println("The list is empty now.");
        } else {
            System.out.println("Remaining cars in the list: " + cars);
        }
    }
}
