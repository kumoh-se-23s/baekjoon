import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Deque<Integer> deque = new ArrayDeque<>();
        ArrayList<Integer> list = new ArrayList<>();

        int n = sc.nextInt();
        int m = sc.nextInt();

        for(int i = 1; i <= n; i++){
            deque.addLast(i);
        }

        while(!deque.isEmpty()){
            for(int i = 1; i < m; i++){
                deque.addLast(deque.pollFirst());
            }
            list.add(deque.pollFirst());
        }

        System.out.print("<");
        for(int i = 0; i < list.size() - 1; i++){
            System.out.print(list.get(i) + ", ");
        }
        System.out.print(list.get(list.size() - 1) + ">");

    }
}


