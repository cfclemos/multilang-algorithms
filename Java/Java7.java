/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 7.							*
 * Descricao: Utiliza-se o cálculo numerico para estimar as raízes de	*
 * uma equação usando o método da bisseção. Deve-se demonstrar as		*
 * iterações e o resultado final.										*
 ************************************************************************/

import java.io.IOException;

public class Java7 {

	public final static double ERROR = 0.0000001;
	
	public static void main(String[] args) throws IOException {
		double a,b;
		
		System.out.print("Digite o limite esquerdo do intervalo: ");
		a = EntradaTeclado.leDouble();
		
		System.out.print("Digite o limite direito do intervalo: ");
		b = EntradaTeclado.leDouble();
	
		System.out.printf("O valor da raiz e: %.10f", bisseccao(a,b));

	}
	
	public static double f(double x){
		return (Math.pow(x, 3)-Math.pow(x, 2)-13*x+8);
	}
	
	public static double medio(double a, double b) {
		return (a+b)/2;
	}
	
	public static double bisseccao(double a, double b) {
		
		// Primeiro verifica se as imagens dos extremos possuem sinais trocados
		if (f(a)*f(b) >=0) {
			System.out.println("O intervalo nao e do Teorema do Valor Intermediario.");
			System.exit(0);
		}
		
		// Calcula a raiz pesquisando no intervalo inicial (como se fosse uma busca binária).
		// Porém, considera erro tolerado. 
		double c = 0.0;
		
		System.out.printf("Iteração 0. Intervalo [%f,%f]\n", a,b);
		
		int contador = 1;
		while((b-a) >= ERROR) {
			c = medio(a,b);
			if (f(c) == 0) {break;}
			else if (f(a)*f(c)<0){b = c;}
			else {a = c;}
			System.out.printf("Iteração %d. Intervalo: [%.10f,%.10f].\n", contador, a,b);
			contador++;
		}
		return c;
	}
}
