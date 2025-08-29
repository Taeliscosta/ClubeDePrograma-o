package codigo;

import java.util.Scanner;

public class Uri1091 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int K, M, N, Y, X, i;

        while(true) {
            K = sc.nextInt();
            if (K == 0) {
                break;
            }
            N = sc.nextInt();
            M = sc.nextInt();

            for (i = 0; i < K; i++) {
                X = sc.nextInt();
                Y = sc.nextInt();

                if (X == N || Y == M) {
                    System.out.println("divisa");
                } else if(X > N && Y > M) {
                    System.out.println("NE");
                } else if(X > N && Y < M) {
                    System.out.println("SE");
                } else if (X < N && Y > M) {
                    System.out.println("NO");
                } else if (X < N && Y < M) {
                    System.out.println("SO");
                }
            }
        }
        sc.close();
    }
}
