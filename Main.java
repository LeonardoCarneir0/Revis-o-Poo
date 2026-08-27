import model.*;
import repository.*;
import service.*;
import util.*;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("João", "12345678901", "joao@email.com");
        Cliente cliente2 = new Cliente("Maria", "22222222222", "maria@email.com");

        Produto notebook = new Produto("Notebook", 3500.0, 10);
        Produto mouse = new Produto("Mouse Gamer", 150.0, 20);
        Produto teclado = new Produto("Teclado Mecânico", 300.0, 15);

        cliente1.adicionarProdutoAoCarrinho(notebook);
        cliente1.adicionarProdutoAoCarrinho(mouse);
        cliente1.listarCarrinho();

        Pedido pedido = new Pedido();
        pedido.adicionarItem(notebook, 2);
        pedido.adicionarItem(mouse, 3);
        pedido.adicionarItem(teclado, 1);
        pedido.listarPedido();

        System.out.println("\n--- Teste de Pagamento ---");
        pedido.finalizarPedido(new Pix());
        pedido.finalizarPedido(new CartaoCredito());
        pedido.finalizarPedido(new Boleto());
        pedido.finalizarPedido(new PayPal());

        System.out.println("\n--- Gerenciador de Clientes ---");
        GerenciadorClientes gerenciadorClientes = new GerenciadorClientes();
        gerenciadorClientes.adicionarCliente(cliente1);
        gerenciadorClientes.adicionarCliente(cliente2);
        gerenciadorClientes.listarClientes();

        System.out.println("\n--- Gerenciador de Produtos (HashSet) ---");
        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();
        gerenciadorProdutos.adicionarProduto(notebook);
        gerenciadorProdutos.adicionarProduto(notebook);
        gerenciadorProdutos.adicionarProduto(mouse);
        gerenciadorProdutos.listarProdutos();

        System.out.println("\n--- Generics ---");
        Caixa<Produto> caixaProduto = new Caixa<>(notebook);
        Produto produtoRecuperado = caixaProduto.getObjeto();
        System.out.println("Produto na caixa: " + produtoRecuperado);

        System.out.println("\n--- Polimorfismo com Herança ---");
        Pessoa pessoa1 = new Cliente("Ana", "33333333333", "ana@email.com");
        Pessoa pessoa2 = new Administrador("Carlos", "44444444444", "carlos@email.com", 7000);
        Pessoa pessoa3 = new Vendedor("José", "55555555555", "jose@email.com", 2500, 10000);

        pessoa1.exibirInformacoes();
        pessoa2.exibirInformacoes();
        pessoa3.exibirInformacoes();
    }
}
