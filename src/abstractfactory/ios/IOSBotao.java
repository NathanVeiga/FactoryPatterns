package abstractfactory.ios;

import abstractfactory.componentes.Botao;

public class IOSBotao implements Botao {

    @Override
    public void renderizar() {
        System.out.println("Renderizando botão iOS");
    }
}