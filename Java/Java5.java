/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 5.							*
 * Descrição: o usuário digita um numero e o programa procura o menor	*
 * número primo abaixo do número indicado.								*
 ************************************************************************/

import java.io.IOException;

public class Java5 {

	public static void main(String[] args) throws IOException {
	
		boolean oneMoreTime;
		int numberUser = 0;
		
		oneMoreTime = true;
		while(oneMoreTime == true) {
			try {
				System.out.print("Type a number: ");
				numberUser = EntradaTeclado.leInt();
				oneMoreTime = false;
			}
			catch (Exception e){
				System.out.print("Invalid value. Try again.");
				oneMoreTime = true;				
			}		
		}
		
		int totalDividers = 0;
		for(int number = numberUser; number > 0; number--) {
			
			totalDividers = 0;
			for(int counter = 1; counter <= number; counter++) {
				if ((number % counter == 0) && (number!= numberUser))
					totalDividers++;
			}
			
			if (totalDividers == 2) {
				System.out.printf("The smallest prime number below %d is %d.", numberUser, number);
				break;
			}
		}
		
		
	}

}