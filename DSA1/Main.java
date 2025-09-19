package DSA1;

public class Main {
    public static void main(String[] args) {
        System.out.println("---- Stack Operations ----");
        StackOperations stack = new StackOperations(5);

        System.out.println("Push 10: " + stack.push(10));
        System.out.println("Push 20: " + stack.push(20));
        System.out.println("Push 30: " + stack.push(30));

        System.out.println("Stack Size: " + stack.size());
        System.out.println("Search 20: " + stack.search(20));
        System.out.println("Search 40: " + stack.search(40));

        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack Size after Pop: " + stack.size());
        System.out.println("Search 20 after Pop: " + stack.search(20));

        System.out.println("\n---- ArrayList Operations ----");
        ArrayListOperations list = new ArrayListOperations();

        System.out.println("Add 5: " + ArrayListOperations.add(5));
        System.out.println("Add 10: " + ArrayListOperations.add(10));
        System.out.println("Add 15: " + ArrayListOperations.add(15));
        System.out.println("Add at index 1 (20): " + ArrayListOperations.add(1, 20));

        System.out.println("Size: " + ArrayListOperations.size());
        System.out.println("Contains 10: " + ArrayListOperations.contains(10));
        System.out.println("Contains 100: " + ArrayListOperations.contains(100));

        System.out.println("Remove index 2: " + ArrayListOperations.remove(2));
        System.out.println("Size after remove: " + ArrayListOperations.size());
    }
}