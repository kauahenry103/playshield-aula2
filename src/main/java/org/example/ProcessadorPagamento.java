package org.example;

public class ProcessadorPagamento {

    private CartaoCredito cartao;

    public ProcessadorPagamento(CartaoCredito cartao){
        this.cartao = cartao;

    }
    public void processarPagamento(double valor) {

        boolean sucesso = cartao.executarVenda(valor);

        if (!sucesso) {

            System.out.println("Pagamento nao realizado");
        }
    }

    public void realizarEstorno(double valor){
        cartao.estornarVenda(valor);
    }
}
