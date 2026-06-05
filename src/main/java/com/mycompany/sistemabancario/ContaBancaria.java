/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemabancario;

/**
 *
 * @author joaop
 */
public abstract class ContaBancaria implements Bloqueavel {
    private String numero;
    private String titular;
    protected double saldo;
    private boolean ativa;

    public ContaBancaria(String numero, String titular, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("Titular nao pode ser nulo ou vazio.");
        }
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.ativa = true;
    }

    public abstract double calcularRendimento();

    public void depositar(double valor) throws OperacaoInvalidaException {
        if (!isAtiva()) throw new OperacaoInvalidaException(numero);
        if (valor <= 0) throw new IllegalArgumentException("Valor deve ser maior que zero.");
        saldo += valor;
    }

    public void sacar(double valor) throws OperacaoInvalidaException {
        if (!isAtiva()) throw new OperacaoInvalidaException(numero);
        if (valor > saldo) throw new SaldoInsuficienteException(saldo, valor);
        saldo -= valor;
    }

    @Override
    public void bloquear() { this.ativa = false; }

    @Override
    public void desbloquear() { this.ativa = true; }

    @Override
    public boolean isAtiva() { return ativa; }

    public String getNumero() { return numero; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
}
