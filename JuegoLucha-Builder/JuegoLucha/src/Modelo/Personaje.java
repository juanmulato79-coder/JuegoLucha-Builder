package Src.Modelo;

import java.util.Random;

/**
 * Clase base del personaje.
 * Ahora acepta atributos adicionales que el Builder puede configurar:
 *  - vida inicial (no fija en 100)
 *  - daño mínimo y máximo (no fijos en 10-30)
 *  - tipo de personaje (para mostrar en mensajes)
 */
public class Personaje implements IPersonaje {

    private String nombre;
    private int puntosDeVida;
    private int minDano;
    private int maxDano;
    private String tipo;

    /**
     * Constructor original — se mantiene para no romper código existente.
     */
    public Personaje(String nombre) {
        this.nombre       = nombre;
        this.puntosDeVida = 100;
        this.minDano      = 10;
        this.maxDano      = 30;
        this.tipo         = "Guerrero";
    }

    /**
     * Constructor extendido usado internamente por el Builder.
     */
    public Personaje(String nombre, int puntosDeVida, int minDano, int maxDano, String tipo) {
        this.nombre       = nombre;
        this.puntosDeVida = puntosDeVida;
        this.minDano      = minDano;
        this.maxDano      = maxDano;
        this.tipo         = tipo;
    }

    @Override
    public void atacar(IPersonaje oponente) {
        Random rand = new Random();
        int dano = rand.nextInt((maxDano - minDano) + 1) + minDano;
        oponente.recibirDano(dano);
        System.out.println("[" + tipo + "] " + nombre
                + " ataca a " + oponente.getNombre()
                + " causando " + dano + " puntos de daño.");
    }

    @Override
    public void recibirDano(int dano) {
        if (dano < 0) return;
        this.puntosDeVida -= dano;
        if (this.puntosDeVida < 0) {
            this.puntosDeVida = 0;
        }
    }

    @Override
    public boolean estaVivo() {
        return this.puntosDeVida > 0;
    }

    @Override
    public String getNombre() {
        return this.nombre;
    }

    @Override
    public int getPuntosDeVida() {
        return this.puntosDeVida;
    }

    public String getTipo() {
        return tipo;
    }
}
