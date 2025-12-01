/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 1.							*
 * Descrição: calcula o valor da raiz quadrada de acordo com o método	*
 * especificado no próprio  (método babilônico).				*
 ************************************************************************/

import java.io.IOException;

public class Java1 {

	final static double ERROR = 0.00000001;
	
	public static void main(String[] args) throws IOException {
		
		double userNumber, estimation, average;
		
		// Coleta dados do numero que iremos extrair a raiz
		System.out.print("Type a number to extract its root: ");
		userNumber = EntradaTeclado.leDouble();
		
		
		// Procurando valor proximo da raiz de X
		estimation = initialApproximation(userNumber);
		
		// Calculando o valor da raiz
		average = average(userNumber, estimation);
		
		// Testa se o valor encontrado está dentro da margem
		// de erro. Caso contrário, continua até objetivo final.
		while(!errorTest(userNumber, average)){
			estimation = approximation(average, estimation);
			average = average(userNumber, estimation);
		}
		
		// Exibe a solução final 
		System.out.printf("\nSOLUTION: %.10f\n", average);

	}
	
	public static double initialApproximation(double n) {
			
		int counter = 0;
		
		for(; counter < n; counter++) {
			double reference = Math.pow(counter, 2);
			
			if (reference == n) { 
				System.out.printf("Solution: %d", counter);
				System.exit(0);
			}
			else if (reference > n){
				counter--;
				break;
			}
		}
		
		return (2.0*counter +1)/2;
	}
	
	public static double approximation(double a, double e) {
		return ((a+e)*1.0)/2;
	}
	
	public static double average(double n, double e) {
		return (n*1.0)/e;
	}
	
	public static boolean errorTest(double n, double e) {
		if (Math.abs(Math.pow(e,2) - n) < ERROR) {
			return true;
		}	
		return false;
	}

}
