package factorymethod.fabrica;

import factorymethod.notificacao.IntNotificacoes;
import factorymethod.notificacao.SMS;

public class SMSFactory extends NotificacaoFactory {

    @Override
    protected IntNotificacoes criarNotificacao() {
        return new SMS();
    }
}