package com.caixa;

public class ResultadoSaque {

    private final int notas100;
    private final int notas50;
    private final int notas20;
    private final int notas10;

    public ResultadoSaque(int notas100, int notas50, int notas20, int notas10) {
        this.notas100 = notas100;
        this.notas50 = notas50;
        this.notas20 = notas20;
        this.notas10 = notas10;
    }

    public int getNotas100() {
        return notas100;
    }

    public int getNotas50() {
        return notas50;
    }

    public int getNotas20() {
        return notas20;
    }

    public int getNotas10() {
        return notas10;
    }
}
