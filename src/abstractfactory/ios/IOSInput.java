package abstractfactory.ios;

import abstractfactory.componentes.Input;

public class IOSInput implements Input {

    @Override
    public void renderizar() {
        System.out.println("Renderizando input iOS");
    }
}