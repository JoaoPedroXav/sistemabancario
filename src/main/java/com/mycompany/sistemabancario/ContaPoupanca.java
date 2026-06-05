/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemabancario;

/**
 *
 * @author joaop
 */
import java.time.LocalDate;

public class ContaPoupanca extends ContaBancaria implements Tributavel {
    private double taxaRendimento;
    private LocalDate ultimoSaque;

    public ContaPoupanca(String numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
        this.taxaRendimento = 0.005;
    }

    @Override
    public double calcularRendimento() {
        return saldo * taxaRendimento;
    }

    @Override
    public void sacar(double valor) throws OperacaoInvalidaException {
        if (!isAtiva()) throw new OperacaoInvalidaException(getNumero());
        if (ultimoSaque != null && ultimoSaque.plusDays(30).isAfter(LocalDate.now())) {
            throw new OperacaoInvalidaException(getNumero());
        }
        if (valor > saldo) throw new SaldoInsuficienteException(saldo, valor);
        saldo -= valor;
        ultimoSaque = LocalDate.now();
    }

    @Override
    public double calcularImposto() {
        return calcularRendimento() * 0.225;
    }
}
