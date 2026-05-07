package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

        public static void main (String[]args){

            CartaoCredito cartao = new CartaoCredito(
                    "123456789",
            "Joao Pedro",
        5000.0,
        "123");


             ProcessadorPagamento processador = new ProcessadorPagamento(cartao);

             processador.processarPagamento(2000);

            System.out.println("limite restante: R$" + cartao.getLimiteDisponivel());

            processador.processarPagamento(4000);

            processador.realizarEstorno(500);

            System.out.println("Limite final: R$" + cartao.getLimiteDisponivel());

        }
    }


