package codigo;

import java.util.Scanner;

public class Uri1542 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int qntdPaginaAtual;
        int qntdDiasAdiantados;
        int qntsPaginaFuturo;
        int resultado;

        qntdPaginaAtual = sc.nextInt();
        while (true) {
            qntdDiasAdiantados = sc.nextInt();
            qntsPaginaFuturo = sc.nextInt();
            resultado = (qntdDiasAdiantados * qntdPaginaAtual * qntsPaginaFuturo)
                    / (qntsPaginaFuturo - qntdPaginaAtual);

            if (resultado == 1) {
                System.out.println(resultado + " pagina");
            } else {
                System.out.println(resultado + " paginas");
            }

            qntdPaginaAtual = sc.nextInt();
            if (qntdPaginaAtual == 0) {
                break;
            }
        }

        sc.close();
    }
}
