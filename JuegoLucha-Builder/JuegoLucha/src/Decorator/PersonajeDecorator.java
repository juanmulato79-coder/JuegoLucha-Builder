package Src.Decorator;

import Src.Modelo.IPersonaje;

public abstract class PersonajeDecorator implements IPersonaje {

    protected IPersonaje personaje;

    public PersonajeDecorator(IPersonaje personaje) {
        this.personaje = personaje;
    }

    public void atacar(IPersonaje oponente) {
        personaje.atacar(oponente);
    }

    public void recibirDano(int dano) {
        personaje.recibirDano(dano);
    }

    public boolean estaVivo() {
        return personaje.estaVivo();
    }

    public String getNombre() {
        return personaje.getNombre();
    }

    public int getPuntosDeVida() {
        return personaje.getPuntosDeVida();
    }
}