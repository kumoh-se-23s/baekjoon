import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        StringBuilder sb = new StringBuilder();
        //숫자용 해시맵
        HashMap<Integer, String> hashInt = new HashMap<>();
        //문자열용 해시맵
        HashMap<String, Integer> hashString = new HashMap<>();

        for(int i = 1; i <= N; i++){
            String str = br.readLine();
            hashInt.put(i, str);
            hashString.put(str, i);
        }

        for(int i = 0; i < M; i++){
            String str = br.readLine();
            if('1' <= str.charAt(0) && str.charAt(0) <= '9'){
                sb.append(hashInt.get(Integer.parseInt(str))).append('\n');
            }
            else{
                sb.append(hashString.get(str)).append('\n');
            }
        }
        System.out.println(sb.toString());
    }
}
