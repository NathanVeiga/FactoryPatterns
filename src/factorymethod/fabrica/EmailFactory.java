package factorymethod.fabrica;

import factorymethod.notificacao.Email;
import factorymethod.notificacao.IntNotificacoes;

public class EmailFactory extends NotificacaoFactory {

    @Override
    protected IntNotificacoes criarNotificacao() {
        return new Email();
    }
}