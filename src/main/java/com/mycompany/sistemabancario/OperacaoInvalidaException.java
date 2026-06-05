/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemabancario;

/**
 *
 * @author joaop
 */
public class OperacaoInvalidaException extends Exception {
    private String numeroConta;

    public OperacaoInvalidaException(String numeroConta) {
        super("Operacao invalida: conta " + numeroConta + " esta bloqueada.");
        this.numeroConta = numeroConta;
    }

    public String getNumeroConta() { return numeroConta; }
}
