package codigo;

import java.util.Scanner;

public class Uri1087 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
      	int px1, py1, px2, py2;
		int resultado = 2;
		int x, y;

		while (true) {
            px1 = sc.nextInt();
            py1 = sc.nextInt();
            px2 = sc.nextInt();
            py2 = sc.nextInt();

            if (px1 == 0 && py1 == 0 && px2 == 0 && py2 == 0) {
                break; // Sai do loop quando todas as entradas forem zero
            }
			x = Math.abs(px1 - px2);
			y = Math.abs(py1 - py2);

			if (px1 == px2 && py1 == py2) {
				resultado = 0;
			    System.out.println(resultado);
			} else if (px1 == px2 && py1 != py2) {
				resultado = 1;
				System.out.println(resultado);
			} else if (px1 != px2 && py1 == py2) {
				resultado = 1;
				System.out.println(resultado);
			} else if (x == y) {
				resultado = 1;
				System.out.println(resultado);
			} else {
				resultado = 2;
				System.out.println(resultado);
			}
		}

		sc.close();
	}

}
