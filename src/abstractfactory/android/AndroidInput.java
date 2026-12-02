package abstractfactory.android;

import abstractfactory.componentes.Input;

public class AndroidInput implements Input {

    @Override
    public void renderizar() {
        System.out.println("Renderizando input Android");
    }
}