package codigo;

import java.util.Scanner;

public class Uri1103 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int H1, H2, M1, M2;
        int inicio, fim;

        while (true) {
            H1 = sc.nextInt();
            M1 = sc.nextInt();
            H2 = sc.nextInt();
            M2 = sc.nextInt();
            if (H1 == 0 && M1 == 0 && H2 == 0 && M2 == 0) {
                break;
            }

            if (H1 == 0) {
                inicio = (24 * 60) + M1;
            } else {
                inicio = (H1 * 60) + M1;
            }
            
            if (H2 == 0) {
                fim = (24 * 60) + M2;
            } else {
                fim = (H2 * 60) + M2;
            }

            if (fim > inicio) {
                System.out.println(fim - inicio);
            } else {
                System.out.println(24*60 - (inicio - fim));
            }
        }
        sc.close();
    }
}
