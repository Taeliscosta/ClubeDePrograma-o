package codigo;

import java.util.Scanner;
//import java.util.Arrays;

public class Uri1025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int qtsCasos = 0;

        while(true) {
            int qtsConsultas = sc.nextInt();
            int qtsMarmores = sc.nextInt();

            if(qtsConsultas == 0 && qtsMarmores == 0) {
                break;
            }

            int marmores[] = new int [qtsMarmores];

            for (int i = 0; i < qtsMarmores; i++) {
                marmores[i] = sc.nextInt();
            }

            System.out.println("CASO# " + ++qtsCasos + ":");

            for (int i = 0; i < qtsConsultas; i++) {
                int num = sc.nextInt();
                int posicao = Buscar(num, marmores);

                if (posicao != -1) {
                    System.out.println(num + " found at " + (posicao+1));
                } else {
                    System.out.println(num + " not found");
                }
            }  
        }
        sc.close();
    }

    public static int Buscar(int num, int marmores[]) {
        int tam = marmores.length;
        for (int i = 0; i < tam; i++) {
            if (marmores[i] == num) {
                return i;
            }
        }
        return -1;
    }
}