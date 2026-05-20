package exercicio4_isp;

public class SistemaEntrega implements EntregaManager, Notificacao {

    @Override
    public void gerenciarEntrega() {
        System.out.println("Gerenciando entrega...");
    }

    @Override
    public void enviarNotificacao() {
        System.out.println("Enviando notificação da entrega...");
    }
}