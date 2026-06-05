/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemabancario;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author joaop
 */
public class SIstemaBancario {

    public static void main(String[] args) {
        List<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaCorrente("001", "Manel", 00.0));
        contas.add(new ContaPoupanca("002", "João Pedro", 5000.0));
        contas.add(new ContaSalario("003", "José", 1500.0));

        System.out.println("Rendimentos");
        for (ContaBancaria conta : contas) {
            System.out.println(conta.getTitular() + ": R$" + conta.calcularRendimento());
        }

        System.out.println("\nTeste SaldoInsuficienteException");
        try {
            contas.get(2).sacar(9999.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\nTeste OperacaoInvalidaException");
        try {
            contas.get(0).bloquear();
            contas.get(0).depositar(100.0);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
