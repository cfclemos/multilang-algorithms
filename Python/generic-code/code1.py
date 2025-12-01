# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 1.
# Descrição: calcula o valor da raiz quadrada de acordo com o método
# especificado no próprio exercício (método babilônico).

from typing import Final

ERROR: Final = 0.00000001

def initial_approximation(n):
    counter = 0

    for counter in range(user_number):
        reference = counter ** 2
        if reference == n:
            print(f'SOLUTION: {counter}')
            exit(0)
        elif reference > n:
            counter = counter - 1
            break
    return (2 * counter + 1) / 2


def approximation(a, e):
    return (a+e)/2


def average_math(n, e):
    return n/e


def error_test(n, e):
    if abs((e**2)-n) < ERROR:
        return True
    return False


user_number = int(input("Enter a number to extract its root: "))

estimation = initial_approximation(user_number)

average = average_math(user_number, estimation)

while not error_test(user_number, estimation):
    estimation = approximation(average, estimation)
    average = average_math(user_number,estimation)

print(f'SOLUTION: {average}')
