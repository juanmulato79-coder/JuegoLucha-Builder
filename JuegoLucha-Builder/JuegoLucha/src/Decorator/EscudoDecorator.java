package Src.Decorator;

import Src.Modelo.IPersonaje;

public class EscudoDecorator extends PersonajeDecorator {

    public EscudoDecorator(IPersonaje personaje) {
        super(personaje);
    }

    @Override
    public void recibirDano(int dano) {
        int reducido = dano - 5;
        if (reducido < 0) reducido = 0;

        System.out.println(getNombre() + " usa ESCUDO  reduce a " + reducido);

        super.recibirDano(reducido);
    }
}