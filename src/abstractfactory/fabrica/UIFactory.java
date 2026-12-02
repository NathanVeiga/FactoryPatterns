package abstractfactory.fabrica;

import abstractfactory.componentes.Botao;
import abstractfactory.componentes.Input;

public interface UIFactory {

    Botao criarBotao();

    Input criarInput();

}