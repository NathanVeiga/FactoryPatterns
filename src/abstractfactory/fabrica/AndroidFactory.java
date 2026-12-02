package abstractfactory.fabrica;

import abstractfactory.android.AndroidBotao;
import abstractfactory.android.AndroidInput;
import abstractfactory.componentes.Botao;
import abstractfactory.componentes.Input;

public class AndroidFactory implements UIFactory {

    @Override
    public Botao criarBotao() {
        return new AndroidBotao();
    }

    @Override
    public Input criarInput() {
        return new AndroidInput();
    }
}