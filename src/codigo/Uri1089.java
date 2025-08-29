package codigo;

import java.util.Scanner;

public class Uri1089 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, i , ans;
        int ondas[] = new int[10050];

        while (true){
            n = sc.nextInt();
            if (n == 0) {
                break;
            }
            for (i = 0; i < n; i++) {
                ondas[i] = sc.nextInt();
            }

            ans = 0;
            for (i = 1; i < n -1; i++) {
                if ((ondas[i] - ondas[i-1]) * (ondas[i] - ondas[i+1]) > 0) {
                    ans += 1;
                }
            }

            if ((ondas[0] - ondas[n-1]) * (ondas[0] - ondas[1]) > 0) {
                ans += 1;
            }
            if ((ondas[n-1] - ondas[n-2]) * (ondas[n-1] - ondas[0]) > 0) {
                ans += 1;
            }
            System.out.println(ans);
        }
        

        sc.close();
    }
}
