# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 7.
# Descricao: Utiliza-se o cálculo numerico para estimar as raízes de
# uma equação usando o método da bisseção. Deve-se demonstrar as
# iterações e o resultado final.

from typing import Final

ERROR: Final = 0.0000001


def bisseccao(a, b):
    if f(a)*f(b) >= 0:
        print("Não é possível realizar os cálculos nesse intervalo.")
        exit(0)

    print(f'Interacao 0. Intervalo: [{a},{b}]')

    contador = 1
    while b-a >= ERROR:
        c = medio(a, b)
        if f(c) == 0:
            break
        elif f(a)*f(c) < 0:
            b = c
        else:
            a = c

        print(f'Interacao {contador}. Intervalo: [{a},{b}]')
        contador += 1

    return c


def f(x):
    return x**3 - x**2 - 13*x + 8


def medio(a, b):
    return (a+b)/2


a = float(input("Digite o limite esquerdo do intervalo: "))
b = float(input("Digite o limite direito do intervalo: "))

print(f'O valor da raiz e: {bisseccao(a,b)}')
