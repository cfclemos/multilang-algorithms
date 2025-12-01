# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 3.
# Descrição: o programa recebe um número inteiro do usuário e monta uma
# árvore com o caracter "*" alinhada à esquerda.

number = int(input("Enter a number 'n': "))

for counter in range(number,0,-1):
    #print(f'Counter: {counter}')
    for counter2 in range(1,counter+1):
        #print(counter2)
        print("*", end='')
    print("")

