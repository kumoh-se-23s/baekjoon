import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[100][100];
        for(int i = 0; i< array.length;i++){
            for(int j = 0; j< array.length;j++){
                array[i][j] = 0;
            }
        }
        int rep = sc.nextInt();
        for(int i = 0; i<rep;i++){
            int x = sc.nextInt(); int y = sc.nextInt();
            for(int j = x; j<x+10;j++){
                for(int k = y; k<y+10 ;k++){
                    array[j][k] += 1;
                }
            }
        }
        int cnt = 0;
        for(int i = 0; i< array.length;i++){
            for(int j = 0; j< array.length; j++){
                if(array[i][j] != 0){
                    cnt++;
                }
            }
        }
        System.out.println(cnt);
    }
}
