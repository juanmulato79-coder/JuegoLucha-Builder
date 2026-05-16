package Src.model;

import Src.Modelo.Personaje;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase Personaje.
 * Cubre el comportamiento base que ya existía en el proyecto original.
 */
@DisplayName("Personaje — pruebas unitarias")
class PersonajeTest {

    private Personaje guerrero;

    @BeforeEach
    void setUp() {
        guerrero = new Personaje("Thor");
    }

    // ── Constructor original ──────────────────────────────────────────────────

    @Test
    @DisplayName("Constructor original: nombre correcto y 100 HP")
    void testCreacionPersonaje() {
        assertEquals("Thor", guerrero.getNombre());
        assertEquals(100, guerrero.getPuntosDeVida());
        assertTrue(guerrero.estaVivo());
    }

    // ── recibirDano ───────────────────────────────────────────────────────────

    @Test
    @DisplayName("recibirDano: reduce HP correctamente")
    void testRecibirDano() {
        guerrero.recibirDano(30);
        assertEquals(70, guerrero.getPuntosDeVida());
    }

    @Test
    @DisplayName("recibirDano: HP nunca baja de 0")
    void testHpNoNegativo() {
        guerrero.recibirDano(150);
        assertEquals(0, guerrero.getPuntosDeVida());
        assertFalse(guerrero.estaVivo());
    }

    @Test
    @DisplayName("recibirDano: daño negativo es ignorado")
    void testDanoNegativoIgnorado() {
        guerrero.recibirDano(-10);
        assertEquals(100, guerrero.getPuntosDeVida());
    }

    @Test
    @DisplayName("recibirDano: daño exactamente igual a HP deja en 0")
    void testDanoExacto() {
        guerrero.recibirDano(100);
        assertEquals(0, guerrero.getPuntosDeVida());
        assertFalse(guerrero.estaVivo());
    }

    // ── atacar ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("atacar: daño al oponente está entre 10 y 30")
    void testRangoAtaque() {
        Personaje oponente = new Personaje("Loki");
        int vidaInicial = oponente.getPuntosDeVida();
        guerrero.atacar(oponente);
        int dano = vidaInicial - oponente.getPuntosDeVida();
        assertTrue(dano >= 10 && dano <= 30,
                "El daño debe estar entre 10 y 30, fue: " + dano);
    }

    // ── Constructor extendido (usado por el Builder) ──────────────────────────

    @Test
    @DisplayName("Constructor extendido: atributos configurados por Builder")
    void testConstructorExtendido() {
        Personaje mago = new Personaje("Gandalf", 80, 20, 45, "Mago");
        assertEquals("Gandalf", mago.getNombre());
        assertEquals(80, mago.getPuntosDeVida());
        assertEquals("Mago", mago.getTipo());
        assertTrue(mago.estaVivo());
    }

    @Test
    @DisplayName("Constructor extendido: rango de daño personalizado respetado")
    void testRangoDanoPersonalizado() {
        Personaje arquero = new Personaje("Legolas", 90, 5, 15, "Arquero");
        Personaje objetivo = new Personaje("Objetivo");

        // 50 ataques — todos deben estar en [5, 15]
        for (int i = 0; i < 50; i++) {
            Personaje t = new Personaje("T");
            arquero.atacar(t);
            int dano = 90 - t.getPuntosDeVida();
            assertTrue(dano >= 5 && dano <= 15,
                    "Daño fuera de rango [5-15]: " + dano);
        }
    }
}
