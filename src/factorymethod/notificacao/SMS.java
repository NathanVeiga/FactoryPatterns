package factorymethod.notificacao;

public class SMS implements IntNotificacoes {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}