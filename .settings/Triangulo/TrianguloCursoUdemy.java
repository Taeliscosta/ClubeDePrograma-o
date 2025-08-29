package TRIANGULO;

import java.util.Locale;
import java.util.Scanner;

public class TrianguloCursoUdemy {
	
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Triangulo x = new Triangulo();
		Triangulo y = new Triangulo();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite os lados do triangulo x:");
		x.a = sc.nextDouble();
		x.b = sc.nextDouble();
		x.c = sc.nextDouble();
		System.out.println("Digite os lados do triangulo y:");
		y.a = sc.nextDouble();
		y.b = sc.nextDouble();
		y.c = sc.nextDouble();
		
		double areaX = x.Area();
		double areaY = y.Area();
	    
		System.out.printf("Triangulo X area: %.4f%n", areaX);
		System.out.printf("Triangulo Y area: %.4f%n", areaY);
		
		if (areaX > areaY) {
			System.out.println("Maior area: X");
		} else {
			System.out.println("Maior area: Y");
		}
		
		sc.close();
	}
}
