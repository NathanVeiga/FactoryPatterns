package abstractfactory.android;

import abstractfactory.componentes.Botao;

public class AndroidBotao implements Botao {

    @Override
    public void renderizar() {
        System.out.println("Renderizando botão Android");
    }
}