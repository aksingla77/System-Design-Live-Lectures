package f16_composition_over_inheritance.good;

public class Main {
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        // stack.remove(1);     does not compile any more: Stack has no remove()
        System.out.println(stack.pop() + " " + stack.pop() + " " + stack.pop());
    }
}
