package exercicio2_ocp;

public class PagamentoPix implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento via PIX: R$ " + valor);
    }
}