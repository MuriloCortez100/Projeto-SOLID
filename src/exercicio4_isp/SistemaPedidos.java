package exercicio4_isp;

public class SistemaPedidos implements PedidoManager, Relatorio {

    @Override
    public void gerenciarPedido() {
        System.out.println("Gerenciando pedidos...");
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Gerando relatório de pedidos...");
    }
}