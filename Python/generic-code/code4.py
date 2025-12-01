# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 4.
# Descrição: o programa recebe um número inteiro do usuário e monta uma
# árvore com o caracter "*" alinhada à direita.

number = int(input("Enter a number 'n': "))
spaces = -1

for counter in range(number, 0, -1):
    spaces += 1

    for counter2 in range(0, spaces):
        print(" ", end='')

    for counter3 in range(1, counter + 1):
        print("*", end='')
    print("")
