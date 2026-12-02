package factorymethod.notificacao;

public class Email implements IntNotificacoes {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando E-mail: " + mensagem);
    }
}