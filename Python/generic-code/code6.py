# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 6.
# Descrição: o programa lê varios números de ponto flutuante até que
# seja digitado o valor 0. É necessário indicar o maior e menor deles.

import sys

one_more_time = True

bigger = sys.float_info.min
smaller = sys.float_info.max

while one_more_time:
    try:
        novo = float(input("Enter a new number: "))

        if novo == 0:
            one_more_time = False
        else:
            if novo > bigger:
                bigger = novo

            if novo < smaller:
                smaller = novo

    except ValueError:
        print("Invalid value. Try again.")

print("")
print("REPORT")
print(f'BIGGER: {bigger}')
print(f'SMALLER: {smaller}')
