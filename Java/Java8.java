/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 8.							*
 * Descricao: Trata-se usar o cálculo numérico iterativo de Newton /    *
 * Raphson com o objeto de estimar as raízes de uma função não linear.  *
 * Na implementação abaixo, o usuario fornece um numero qualquer e o    *
 * programa retorna a raiz mais próxima. Mostra-se as iterações e		*
 * também os valores de intervalos pesquisados.							*
 ************************************************************************/

import java.io.IOException;

public class Java8 {

	public final static double ERROR = 0.0000001;
	
	public static void main(String[] args) throws IOException {

		// É a coordenada das abscissas do ponto conhecido.
		double x;
		
		System.out.print("Digite o X do ponto conhecido: ");
		x = EntradaTeclado.leDouble();
		
		System.out.printf("SOLUCAO: %.10f", newtonRaphson(x));
	}
	
	public static double f(double x) {
		return (Math.pow(x, 3)-Math.pow(x, 2)-13*x+8);
	}
	
	public static double fDiff(double x){
		return (3*Math.pow(x, 2)-2*x - 13)*1.0;
	}
	
	public static double newtonRaphson(double x) {
		
		double g = f(x)*1.0/fDiff(x);
		
		int contador = 0;
		while(Math.abs(g) >= ERROR) {
			
			// A fórmula original não separa x de g. Porém,
			// é conveniente realizar a separação (serve para parar a iteração).
			
			g = f(x)*1.0/fDiff(x);
			x = x-g;
			
			System.out.printf("Iteracao: %d. Valor: %.10f.\n", contador, x);
			contador++;
		}
		return x;
	}

}
