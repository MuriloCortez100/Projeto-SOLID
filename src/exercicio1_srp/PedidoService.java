package exercicio1_srp;

public class PedidoService {

    public void exibirPedido(Pedido pedido) {
        System.out.println("Pedido ID: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Valor: R$ " + pedido.getValor());
    }
}