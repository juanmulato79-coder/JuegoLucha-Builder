package Src.Builder;

import Src.Modelo.Personaje;

/**
 * PATRÓN BUILDER — PersonajeBuilder
 *
 * Problema que resuelve:
 *   El constructor original solo acepta el nombre y fija todos los demás
 *   atributos (vida=100, daño 10-30, tipo=Guerrero).  Si queremos crear
 *   personajes variados (Mago, Tanque, Arquero…) tendríamos que añadir
 *   constructores con muchos parámetros o setters públicos que rompen la
 *   encapsulación.
 *
 * Solución Builder:
 *   El Builder acumula los atributos paso a paso con métodos fluentes
 *   (method chaining) y llama al constructor extendido de Personaje solo
 *   al final, con build().  El código cliente queda legible y no necesita
 *   conocer el orden de los parámetros.
 *
 * Uso básico:
 *   Personaje mago = new PersonajeBuilder("Gandalf")
 *                         .tipo("Mago")
 *                         .vida(80)
 *                         .dano(20, 45)
 *                         .build();
 */
public class PersonajeBuilder {

    // Atributos con valores por defecto (mismos que el constructor original)
    private final String nombre;
    private int puntosDeVida = 100;
    private int minDano      = 10;
    private int maxDano      = 30;
    private String tipo      = "Guerrero";

    /**
     * El nombre es obligatorio: se pasa en el constructor del Builder.
     */
    public PersonajeBuilder(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del personaje no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    /**
     * Define el tipo de personaje (Mago, Arquero, Tanque, etc.).
     */
    public PersonajeBuilder tipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    /**
     * Define los puntos de vida iniciales.
     * @param vida  debe ser > 0
     */
    public PersonajeBuilder vida(int vida) {
        if (vida <= 0) {
            throw new IllegalArgumentException("Los puntos de vida deben ser mayores a 0.");
        }
        this.puntosDeVida = vida;
        return this;
    }

    /**
     * Define el rango de daño del personaje.
     * @param min  daño mínimo (>= 0)
     * @param max  daño máximo (> min)
     */
    public PersonajeBuilder dano(int min, int max) {
        if (min < 0 || max <= min) {
            throw new IllegalArgumentException(
                "El daño mínimo debe ser >= 0 y el máximo debe ser mayor al mínimo.");
        }
        this.minDano = min;
        this.maxDano = max;
        return this;
    }

    /**
     * Construye y retorna el Personaje con los atributos configurados.
     */
    public Personaje build() {
        return new Personaje(nombre, puntosDeVida, minDano, maxDano, tipo);
    }
}
