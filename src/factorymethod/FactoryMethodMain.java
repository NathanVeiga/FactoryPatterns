package factorymethod;

import factorymethod.fabrica.EmailFactory;
import factorymethod.fabrica.NotificacaoFactory;
import factorymethod.fabrica.SMSFactory;

public class FactoryMethodMain {

    public static void main(String[] args) {

        NotificacaoFactory emailFactory = new EmailFactory();
        executar(emailFactory, "Olá! Este é um teste de e-mail.");

        NotificacaoFactory smsFactory = new SMSFactory();
        executar(smsFactory, "Olá! Este é um teste de SMS.");
    }

    private static void executar(NotificacaoFactory factory, String mensagem) {
        factory.enviarNotificacao(mensagem);
    }
}