import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        HashSet<String> hashSet = new HashSet<>();

        for(int i = 0; i < N; i++){
            hashSet.add(sc.next());
        }

        List<String> list = new ArrayList<>();
        for(int i = 0; i < M; i++){
            String input = sc.next();
            if(hashSet.contains(input)){
                list.add(input);
            }
        }

        Collections.sort(list);

        System.out.println(list.size());
        for(int i = 0; i < list.size(); i++){
            System.out.println(list.get(i));
        }
    }
}
