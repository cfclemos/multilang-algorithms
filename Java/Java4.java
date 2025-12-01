/************************************************************************
 * Universidade de São Paulo - USP										*
 * Aluno: Carlos Filipe de Castro Lemos									*
 * nUSP: 12542630														*
 * Disciplina: Programação Orientada a Objetos (POO)					*
 * Exercicios para entrega: #1 - Exercicio 4.							*
 * Descrição: o programa recebe um número inteiro do usuário e monta uma*
 * árvore com o caracter "*" alinhada à direita.						*
 ************************************************************************/

import java.io.IOException;

public class Java4 {

	public static void main(String[] args) throws IOException {

		int number = 0, space = 0;
		
		System.out.print("Type a number n: ");
		number = EntradaTeclado.leInt();
		
		for(int counter = number; counter > 0; counter--) {
			for (int spaces = 0; spaces < space; spaces++) {
				System.out.print(" ");
			}
			
			for (int asterisk = number; asterisk >0; asterisk--) {
				System.out.print("*");
			}
			System.out.print("\n");
			number--;
			space++;
		}
		
	}

}