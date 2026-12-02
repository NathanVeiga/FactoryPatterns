package factorymethod.fabrica;

import factorymethod.notificacao.IntNotificacoes;

public abstract class NotificacaoFactory {

    protected abstract IntNotificacoes criarNotificacao();

    public void enviarNotificacao(String mensagem) {
        IntNotificacoes notificacao = criarNotificacao();
        notificacao.enviar(mensagem);
    }
}