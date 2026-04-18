package com.caixa;

public class CaixaEletronico {

    private final ImpressoraResultado impressora;

    // O construtor recebe a impressora
    public CaixaEletronico(ImpressoraResultado impressora) {
        this.impressora = impressora;
    }

    public ResultadoSaque sacar(int valor) {

        // Regra 1: Não pode sacar zero ou negativo
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        // Regra 2: Como a menor nota é 10, o valor tem que ser múltiplo de 10 (ex: não pode sacar R$ 35)
        if (valor % 10 != 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        int restante = valor;

        // Calcula as notas usando divisão (/) e pega o resto usando módulo (%)
        int notas100 = restante / 100;
        restante = restante % 100;

        int notas50 = restante / 50;
        restante = restante % 50;

        int notas20 = restante / 20;
        restante = restante % 20;

        int notas10 = restante / 10;
        restante = restante % 10;

        // Se sobrou algum valor que não deu pra dar em notas, dá erro (por segurança)
        if (restante != 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        // Cria o pacote com as notas contadas
        ResultadoSaque resultado = new ResultadoSaque(notas100, notas50, notas20, notas10);

        // Se a impressora existir, manda imprimir o recibo
        if (impressora != null) {
            impressora.imprimir(resultado);
        }

        return resultado;
    }
}