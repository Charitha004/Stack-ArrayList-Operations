package DSA1;

public class  StackOperations {
    static int[] a;
    static int top;
    static int n;

    public StackOperations(int n) {
        this.n = n;
        a = new int[n];
        top = 0;
    }

    public boolean push(int x) {
        if (top == n) {
            return false;
        }
        a[top++] = x;
        return true;
    }

    public int pop() {
        if (top == 0) {
            return -1;
        }
        return a[--top];
    }

    public int size() {
        return top;
    }

    public boolean search(int x) {
        for (int i = 0; i < top; i++) {
            if (a[i] == x) {
                return true;
            }
        }
        return false;
    }


//    public static void main(String[] args) {
//        StackOperations stack = new StackOperations(5);
//
//        System.out.println(stack.push(10));
//        System.out.println(stack.push(20));
//        System.out.println(stack.push(30));
//
//        System.out.println(stack.size());
//
//        System.out.println(stack.search(20));
//        System.out.println(stack.search(40));
//
//        System.out.println(stack.pop());
//        System.out.println(stack.size());
//
//        System.out.println(stack.search(20));
//
//    }
}