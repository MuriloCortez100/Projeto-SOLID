import exercicio1_srp.Pedido;
import exercicio1_srp.PedidoRepository;
import exercicio1_srp.PedidoService;
import exercicio2_ocp.Pagamento;
import exercicio2_ocp.PagamentoCartao;
import exercicio2_ocp.PagamentoPix;
import exercicio3_lsp.Bebida;
import exercicio3_lsp.Hamburguer;
import exercicio3_lsp.Pizza;
import exercicio3_lsp.Produto;
import exercicio4_isp.SistemaEntrega;
import exercicio4_isp.SistemaPedidos;
import exercicio5_dip.CanalNotificacao;
import exercicio5_dip.EmailNotificacao;
import exercicio5_dip.SistemaNotificacao;

public class Main {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(1, "Murilo", 89.90);

        PedidoRepository repository = new PedidoRepository();
        PedidoService service = new PedidoService();

        repository.salvar(pedido);
        service.exibirPedido(pedido);

        System.out.println("------------------");

        Pagamento pix = new PagamentoPix();
        pix.pagar(89.90);

        Pagamento cartao = new PagamentoCartao();
        cartao.pagar(50.00);

        System.out.println("------------------");

        Produto pizza = new Pizza("Pizza Calabresa", 70.00);
        Produto hamburguer = new Hamburguer("X-Burger", 35.00);
        Produto bebida = new Bebida("Refrigerante", 8.00);

        pizza.exibirProduto();
        hamburguer.exibirProduto();
        bebida.exibirProduto();

        System.out.println("------------------");

        SistemaPedidos sistemaPedidos = new SistemaPedidos();
        sistemaPedidos.gerenciarPedido();
        sistemaPedidos.gerarRelatorio();

        SistemaEntrega sistemaEntrega = new SistemaEntrega();
        sistemaEntrega.gerenciarEntrega();
        sistemaEntrega.enviarNotificacao();

        System.out.println("------------------");

        CanalNotificacao email = new EmailNotificacao();

        SistemaNotificacao sistema = new SistemaNotificacao(email);
        sistema.notificar("Seu pedido saiu para entrega!");
    }
}