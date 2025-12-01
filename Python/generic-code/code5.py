# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 5.
# Descrição: o usuário digita um numero e o programa procura o menor
# número primo abaixo do número indicado.

oneMoreTime = True

while oneMoreTime:
    try:
        number_user = int(input("Enter a number: "))
        oneMoreTime = False
    except ValueError:
        print("Invalid value. Try again.")

for counter in range(number_user-1, 0, -1):
    totalDividers = 0

    for counter2 in range(1, counter+1, 1):
        if counter % counter2 == 0:
            totalDividers += 1

    if totalDividers == 2:
        print(f'The smallest prime number below {number_user} is {counter2}')
        break

