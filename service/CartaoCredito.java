package service;

public class CartaoCredito implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado no cartão.");
        System.out.println("Valor: R$ " + valor);
    }
}
