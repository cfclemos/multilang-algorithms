/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 6.							*
 * Descrição: o programa lê varios números de ponto flutuante até que	*
 * seja digitado o valor 0. É necessário indicar o maior e menor deles. *
 ************************************************************************/

public class Java6 {

	public static void main(String[] args) {
		
		boolean oneMoreTime;
		double numberUser;
		double bigger = Double.MIN_VALUE;
		double smaller = Double.MAX_VALUE;
		
		oneMoreTime = true;
		while(oneMoreTime == true) {
			try {
				System.out.println("Type a number: \n");
				numberUser = EntradaTeclado.leDouble();
						
				if (numberUser == 0) {
					oneMoreTime = false;
				}
				else {
					if (numberUser > bigger) {
						bigger = numberUser;
					}
					
					if (numberUser < smaller) {
						smaller = numberUser;
					}
				}
			}
			catch (Exception e){
				System.out.println("Invalid value. Try again.");				
			}		
		}
		
		System.out.printf("\n\n4REPORT\n\n");
		System.out.printf("Bigger: %.3f\n", bigger);
		System.out.printf("Smaller: %.3f\n", smaller);
	}

}
