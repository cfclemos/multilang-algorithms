# Universidade de São Paulo - USP
# Aluno: Carlos Filipe de Castro Lemos
# nUSP: 12542630
# Disciplina: Programação Orientada a Objetos (POO)
# Exercicios para entrega: #1 - Exercicio 8.
# Descricao: Trata-se de usar o cálculo numérico iterativo de Newton /
# Raphson com o objeto de estimar as raízes de uma função não linear.
# Na implementação abaixo, o usuario fornece um numero qualquer e o
# programa retorna a raiz mais próxima. Mostra-se as iterações e
# também os valores de intervalos pesquisados.

from typing import Final

ERROR: Final = 0.0000001

def newton_raphson(x):
    g = f(x)/fDiff(x)

    contador = 0
    while abs(g) >= ERROR:
        g = f(x) / fDiff(x)
        x = x - g

        print(f'Interacao {contador}. Valor: {x}')
        contador += 1

    return x


def f(x):
    return x**3 - x**2 - 13*x + 8

def fDiff(x):
    return 3*(x**2) - 2*x - 13


x = float(input("Digite a coordenada X do ponto conhecido: "))
print(f'SOLUCAO: {newton_raphson(x)}')
