package codigo;

import java.util.Scanner;

public class Uri1467 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A, B, C;

        while (sc.hasNextInt()) {
            A = sc.nextInt();
            B = sc.nextInt();
            C = sc.nextInt();

            if (A == B && B == C) {
                System.out.println("*");
            } else if (A != B && B == C) {
                System.out.println("A");
            } else if (B != A && A == C) {
                System.out.println("B");
            }  else {
                System.out.println("C");
            }

        }
        sc.close();
    }
}
