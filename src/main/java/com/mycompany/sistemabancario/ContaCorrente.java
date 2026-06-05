/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemabancario;

/**
 *
 * @author joaop
 */
public class ContaCorrente extends ContaBancaria implements Tributavel {
    private double limiteEspecial;

    public ContaCorrente(String numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
        this.limiteEspecial = 1000.0;
    }

    @Override
    public double calcularRendimento() {
        return 0.0;
    }

    @Override
    public void sacar(double valor) throws OperacaoInvalidaException {
        if (!isAtiva()) throw new OperacaoInvalidaException(getNumero());
        if (valor > saldo + limiteEspecial) throw new SaldoInsuficienteException(saldo, valor);
        saldo -= valor;
    }

    @Override
    public double calcularImposto() {
        return saldo * 0.0038;
    }
}
