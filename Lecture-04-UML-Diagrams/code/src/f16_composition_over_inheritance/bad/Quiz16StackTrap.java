package f16_composition_over_inheritance.bad;

public class Quiz16StackTrap {
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.remove(1);
        System.out.println(stack.pop() + " " + stack.pop());
    }
}
