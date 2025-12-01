# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 2.
# Descrição: implementa-se um programa que resolve equação do segundo
# grau. Os coeficientes são testados havendo tratamento das exceções.

import math


def read_value(string):
    one_more_time = True;
    while one_more_time:
        try:
            x = float(input("Enter a number {}: ".format(string)))
            one_more_time = False;
        except ValueError:
            print("This is not a valid number.")
    return x


def delta(a, b, c):
    value = b ** 2 - 4 * a * c
    if value < 0:
        print("Negative root. It can't be solve in real numbers.")
        exit(0)
    return value


def root1(a, b, c):
    return (-b + math.sqrt(delta(a, b, c))) / 2 * a


def root2(a, b, c):
    return (-b - math.sqrt(delta(a, b, c))) / 2 * a


def report(a, b, c):
    print("REPORT")
    print(f'a: {a}')
    print(f'b: {b}')
    print(f'c: {c}')
    print(f'Delta: {delta(a,b,c)}')
    print(f'Root1: {root1(a,b,c)}')
    print(f'Root2: {root2(a,b,c)}')


a = read_value("'a'")
if a == 0:
    print("It is not a quadractic equation. Please try again.")
    exit(0)

b = read_value("'b'")
c = read_value("'c'")

report(a, b, c)
