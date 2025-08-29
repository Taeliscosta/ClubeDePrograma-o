package codigo;

import java.util.Scanner;
import java.util.Arrays;

public class Uri1514 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m, n;
    
        while(true) {
            n = sc.nextInt();
            m = sc.nextInt();
            if (n == 0 && m == 0) {
                break;
            }
            int lin[] = new int[n];
            Arrays.fill(lin, 0);
            int col[] = new int[m];
            Arrays.fill(col, 0);
            for (int i = 0; i < n; i++){
                for (int j = 0; j < m; j++){
                    int x = sc.nextInt();
                    lin[i] += x;
                    col[j] += x;
                }
            }
            int b1 = 1, b2 = 1, b3 = 1, b4 = 1;
            for (int i = 0; i < n; i++){
                if (lin[i] == m) b1 = 0;
                if (lin[i] == 0) b2 = 0;
            }
            for (int i = 0; i < m; i++){
                if (col[i] == n) b3 = 0;
                if (col[i] == 0) b4 = 0;
            }
            System.out.println(b1 + b2 + b3 + b4);
        }
        sc.close();
    }
}
