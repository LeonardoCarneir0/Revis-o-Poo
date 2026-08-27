package service;

public class Boleto implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento realizado por boleto.");
        System.out.println("Valor: R$ " + valor);
    }
}
