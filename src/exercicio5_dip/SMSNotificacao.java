package exercicio5_dip;

public class SMSNotificacao implements CanalNotificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS enviado: " + mensagem);
    }
}