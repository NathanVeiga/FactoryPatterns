package abstractfactory;

import abstractfactory.componentes.Botao;
import abstractfactory.componentes.Input;
import abstractfactory.fabrica.AndroidFactory;
import abstractfactory.fabrica.IOSFactory;
import abstractfactory.fabrica.UIFactory;

public class AbstractFactoryMain {

    public static void main(String[] args) {

        renderizarTela(new AndroidFactory());

        System.out.println("--------------------");

        renderizarTela(new IOSFactory());
    }

    private static void renderizarTela(UIFactory factory) {

        Botao botao = factory.criarBotao();
        Input input = factory.criarInput();

        botao.renderizar();
        input.renderizar();
    }
}