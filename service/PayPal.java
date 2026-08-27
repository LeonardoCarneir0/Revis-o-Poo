package service;

public class PayPal implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado pelo PayPal.");
        System.out.println("Valor: R$ " + valor);
    }
}
