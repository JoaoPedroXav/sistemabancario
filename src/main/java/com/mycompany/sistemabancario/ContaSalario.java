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

public class ContaSalario extends ContaBancaria {
    private LocalDate ultimoSaque;

    public ContaSalario(String numero, String titular, double saldoInicial) {
        super(numero, titular, saldoInicial);
    }

    @Override
    public double calcularRendimento() {
        return 0.0;
    }

    @Override
    public void sacar(double valor) throws OperacaoInvalidaException {
        if (!isAtiva()) throw new OperacaoInvalidaException(getNumero());
        if (ultimoSaque != null && ultimoSaque.getMonth() == LocalDate.now().getMonth()
                && ultimoSaque.getYear() == LocalDate.now().getYear()) {
            throw new OperacaoInvalidaException(getNumero());
        }
        if (valor > saldo) throw new SaldoInsuficienteException(saldo, valor);
        saldo -= valor;
        ultimoSaque = LocalDate.now();
    }
}
