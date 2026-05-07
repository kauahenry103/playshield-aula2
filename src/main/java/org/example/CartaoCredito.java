package org.example;

public class CartaoCredito {

    private String numeroCartao;
    private String titular;
    private double limiteDisponivel;
    private String cvv;

    public CartaoCredito(String numeroCartao,
                         String titular,
                         double limiteDisponivel,
                         String cvv) {
          this.numeroCartao = numeroCartao;
          this.titular = titular;
          this.limiteDisponivel = limiteDisponivel;
          this.cvv = cvv;

    }

    public String getTitular(){
        return titular;

    }

    public double getLimiteDisponivel(){
        return limiteDisponivel;

    }

    public void alterarLimite(double novoLimite){
        if (novoLimite >=0) {
            this.limiteDisponivel = novoLimite;
        } else {
            System.out.println("Limite invalido");
        }
    }

    public boolean executarVenda(double valor) {
        if (valor <=0) {

            System.out.println("Valor invalido");
            return false;
        }
        limiteDisponivel -= valor;

        System.out.println("venda realizada com sucesso: R$" + valor);
         return true;
    }

    public void estornarVenda(double valor) {
        if (valor > 0) {

            limiteDisponivel += valor;
            System.out.println("Estorno realizado: R$" + valor);
        }
    }
}
