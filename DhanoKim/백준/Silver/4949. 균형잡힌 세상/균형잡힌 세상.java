//public class Main {
//    public static void main(String[] args) {
//
//    }
//}

import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String str = sc.nextLine();
            if (str.equals(".")) {
                break;
            }
            System.out.println(solve(str));
        }
    }
    public static String solve(String str) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '(' || c == '[') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.empty() || stack.peek() != '(') 
                    return "no";
                
                stack.pop();
            } else if (c == ']') {
                if (stack.empty() || stack.peek() != '[') 
                    return "no";
                
                stack.pop();
            }
        }

        return stack.empty() ? "yes" : "no";
    }
}


