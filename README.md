# Desafio: Controle de Fluxo em Java (CLI)

Este projeto em Java recebe dois números inteiros informados pelo usuário via terminal e realiza uma contagem de interações baseada na diferença entre eles.

Se o **primeiro parâmetro** for maior que o **segundo**, o sistema lança uma exceção customizada (`ParametrosInvalidosException`) com a mensagem:

`O segundo parâmetro deve ser maior do que o primeiro`

Caso contrário, o programa calcula a diferença entre os dois números e imprime no console:

`Imprimindo o número X`

...até alcançar o valor da diferença.


---


## Exemplo de execução

### Entradas:
`1º parâmetro:` 12<br>
`2º parâmetro:` 30

### Saídas:
`Imprimindo o número 1`<br>
`Imprimindo o número 2`<br>
...<br>
`Imprimindo o número 18`
