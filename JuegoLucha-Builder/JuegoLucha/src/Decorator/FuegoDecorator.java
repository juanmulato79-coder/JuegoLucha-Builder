package Src.Decorator;

import java.util.Random;

import Src.Modelo.IPersonaje;

public class FuegoDecorator extends PersonajeDecorator {

    public FuegoDecorator(IPersonaje personaje) {
        super(personaje);
    }

    @Override
    public void atacar(IPersonaje oponente) {
        super.atacar(oponente);

        int extra = new Random().nextInt(10) + 5;
        oponente.recibirDano(extra);

        System.out.println(getNombre() + " usa FUEGO  +" + extra);
    }
}
