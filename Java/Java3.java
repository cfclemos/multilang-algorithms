/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 3.							*
 * Descrição: o programa recebe um número inteiro do usuário e monta uma*
 * árvore com o caracter "*" alinhada à esquerda.						*
 ************************************************************************/

import java.io.IOException;

public class Java3 {

	public static void main(String[] args) throws IOException {

		int number = 0;
		
		System.out.printf("Type a number n: ");
		number = EntradaTeclado.leInt();
		
		System.out.println("");
		for(int counter = number; counter >= 0; counter--) {
			for (int asterisk = number; asterisk > 0; asterisk--) {
				System.out.print("*");
			}
			System.out.print("\n");
			number--;
		}
		
	}

}