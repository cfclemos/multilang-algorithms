/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 2.							*
 * Descrição: implementa-se um programa que resolve equação do segundo	*
 * grau. Os coeficientes são testados havendo tratamento das exceções.	*
 ************************************************************************/

import java.io.IOException;

public class Java2 {

	public static void main(String[] args) throws IOException {
		
		double a = 0, b = 0, c = 0;
		
		System.out.print("Enter the coefficient a. ");
		a = leCoeficiente();
		
		System.out.print("Enter the coefficient b. ");
		b = leCoeficiente();
		
		System.out.print("Enter the coefficient c. ");
		c = leCoeficiente();
		
		report(a,b,c);
		
	}
	
	public static double delta(double a, double b, double c) {
		
		double delta = (Math.pow(b, 2) - 4*a*c);
		
		if (delta < 0) {
			System.out.print("Negative delta. Unable to calculate result.");
			System.exit(0);
		}
		
		return delta;
	}
	
	public static double leCoeficiente() {
		
		boolean oneMoreTime;
		double value = 0;
		
		oneMoreTime = true;
		
		while(oneMoreTime == true) {
			try {
				System.out.print("Enter new value: ");
				value = EntradaTeclado.leDouble();
				oneMoreTime = false;
			}
			catch (Exception e){
				System.out.print("Invalid value. ");
				oneMoreTime = true;				
			}	
		}
		return value;
	}
	
	
	public static double raiz1(double a, double b, double c) {			
		return (-b + Math.sqrt(delta(a,b,c)))/(2*a);
	}
	
	
	public static double raiz2(double a, double b, double c) {
		return (-b - Math.sqrt(delta(a,b,c)))/(2*a);
	}
	
	
	public static void report(double a, double b, double c) {
		System.out.printf("REPORT\n");
		System.out.printf("a: %f\n", a);
		System.out.printf("b: %f\n", b);
		System.out.printf("c: %f\n", c);
		System.out.printf("Delta: %f\n", delta(a,b,c));
		System.out.printf("X1: %f\n", raiz1(a,b,c));
		System.out.printf("X2: %f", raiz2(a,b,c));
	}

}
