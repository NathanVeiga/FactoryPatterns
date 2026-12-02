package abstractfactory.fabrica;

import abstractfactory.ios.IOSBotao;
import abstractfactory.ios.IOSInput;
import abstractfactory.componentes.Botao;
import abstractfactory.componentes.Input;

public class IOSFactory implements UIFactory {

    @Override
    public Botao criarBotao() {
        return new IOSBotao();
    }

    @Override
    public Input criarInput() {
        return new IOSInput();
    }
}