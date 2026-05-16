package Src.Main;

import Src.Builder.PersonajeBuilder;
import Src.Decorator.EscudoDecorator;
import Src.Decorator.FuegoDecorator;
import Src.Modelo.IPersonaje;
import Src.Modelo.Personaje;

/**
 * Punto de entrada del juego.
 *
 * Demuestra cómo los patrones Builder y Decorator se complementan:
 *
 *  1. Builder  → crea personajes con atributos personalizados (vida, daño, tipo).
 *  2. Decorator → añade habilidades dinámicas sobre el personaje ya construido.
 */
public class Main {

    public static void main(String[] args) {

        // ── PASO 1: construir personajes con el BUILDER ───────────────────────
        //
        // Antes (código original):
        //   IPersonaje p1 = new Personaje("Thor");   // siempre 100 HP, daño 10-30
        //
        // Ahora con Builder: cada personaje tiene atributos propios, legibles y
        // sin necesidad de un constructor con 5 parámetros en línea.

        Personaje base1 = new PersonajeBuilder("Thor")
                .tipo("Guerrero")
                .vida(120)          // más resistente
                .dano(15, 35)       // daño ligeramente mayor
                .build();

        Personaje base2 = new PersonajeBuilder("Loki")
                .tipo("Mago")
                .vida(80)           // más frágil
                .dano(20, 45)       // pero golpea más fuerte
                .build();

        // ── PASO 2: aplicar DECORATORS sobre los personajes base ──────────────
        //
        // El Decorator envuelve el IPersonaje sin modificar su clase.
        // Se pueden apilar: FuegoDecorator(EscudoDecorator(base)) etc.

        IPersonaje p1 = new FuegoDecorator(base1);   // Thor ataca con fuego extra
        IPersonaje p2 = new EscudoDecorator(base2);  // Loki reduce el daño recibido

        // ── PASO 3: bucle de combate (igual que el original) ─────────────────
        System.out.println("\n⚔  ¡COMIENZA LA PELEA!  ⚔");
        System.out.printf("  %s (%s) vs %s (%s)%n%n",
                p1.getNombre(), base1.getTipo(),
                p2.getNombre(), base2.getTipo());

        int turno = 1;
        while (p1.estaVivo() && p2.estaVivo()) {
            System.out.println("--- Turno " + turno++ + " ---");
            p1.atacar(p2);
            System.out.printf("  %s HP: %d%n", p2.getNombre(), p2.getPuntosDeVida());

            if (p2.estaVivo()) {
                p2.atacar(p1);
                System.out.printf("  %s HP: %d%n%n", p1.getNombre(), p1.getPuntosDeVida());
            }
        }

        System.out.println("\n🏆 GANADOR: " +
                (p1.estaVivo() ? p1.getNombre() : p2.getNombre()));
    }
}
