package Src.builder;

import Src.Builder.PersonajeBuilder;
import Src.Modelo.Personaje;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para el patrón Builder (PersonajeBuilder).
 *
 * Verifica:
 *  - Valores por defecto cuando no se llama a un método fluente.
 *  - Configuración correcta de cada atributo.
 *  - Validaciones y excepciones ante datos inválidos.
 *  - Method chaining (encadenamiento de métodos).
 */
@DisplayName("PersonajeBuilder — pruebas unitarias")
class PersonajeBuilderTest {

    // ── Valores por defecto ───────────────────────────────────────────────────

    @Test
    @DisplayName("build() solo con nombre: valores por defecto aplicados")
    void testValoresPorDefecto() {
        Personaje p = new PersonajeBuilder("Guerrero").build();

        assertEquals("Guerrero", p.getNombre());
        assertEquals(100, p.getPuntosDeVida());   // default
        assertEquals("Guerrero", p.getTipo());    // default
        assertTrue(p.estaVivo());
    }

    // ── Configuración individual de atributos ─────────────────────────────────

    @Test
    @DisplayName("vida(): establece puntos de vida correctamente")
    void testVidaPersonalizada() {
        Personaje tanque = new PersonajeBuilder("Tanque")
                .vida(200)
                .build();
        assertEquals(200, tanque.getPuntosDeVida());
    }

    @Test
    @DisplayName("tipo(): establece tipo de personaje correctamente")
    void testTipoPersonalizado() {
        Personaje mago = new PersonajeBuilder("Merlín")
                .tipo("Mago")
                .build();
        assertEquals("Mago", mago.getTipo());
    }

    @Test
    @DisplayName("dano(): establece rango de daño correctamente")
    void testDanoPersonalizado() {
        // Verificamos que el rango personalizado se aplica: 30 ataques deben
        // caer todos en [25, 50].
        Personaje arquero = new PersonajeBuilder("Legolas")
                .dano(25, 50)
                .build();
        Personaje objetivo = new PersonajeBuilder("Dummy").build();

        for (int i = 0; i < 30; i++) {
            Personaje t = new PersonajeBuilder("T").vida(1000).build();
            arquero.atacar(t);
            int dano = 1000 - t.getPuntosDeVida();
            assertTrue(dano >= 25 && dano <= 50,
                    "Daño fuera del rango [25-50]: " + dano);
        }
    }

    // ── Method chaining ───────────────────────────────────────────────────────

    @Test
    @DisplayName("Method chaining: todos los atributos en una sola cadena")
    void testMethodChaining() {
        Personaje mago = new PersonajeBuilder("Gandalf")
                .tipo("Mago")
                .vida(80)
                .dano(20, 45)
                .build();

        assertEquals("Gandalf", mago.getNombre());
        assertEquals("Mago",    mago.getTipo());
        assertEquals(80,         mago.getPuntosDeVida());
        assertTrue(mago.estaVivo());
    }

    @Test
    @DisplayName("Dos builds independientes no comparten estado")
    void testBuildsIndependientes() {
        Personaje p1 = new PersonajeBuilder("Alpha").vida(150).build();
        Personaje p2 = new PersonajeBuilder("Beta").vida(60).build();

        p1.recibirDano(50);

        assertEquals(100, p1.getPuntosDeVida());
        assertEquals(60,  p2.getPuntosDeVida()); // p2 no se ve afectado
    }

    // ── Validaciones / excepciones ────────────────────────────────────────────

    @Test
    @DisplayName("Constructor: nombre vacío lanza IllegalArgumentException")
    void testNombreVacio() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder(""));
    }

    @Test
    @DisplayName("Constructor: nombre nulo lanza IllegalArgumentException")
    void testNombreNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder(null));
    }

    @Test
    @DisplayName("vida(): valor 0 lanza IllegalArgumentException")
    void testVidaCero() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder("Test").vida(0));
    }

    @Test
    @DisplayName("vida(): valor negativo lanza IllegalArgumentException")
    void testVidaNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder("Test").vida(-10));
    }

    @Test
    @DisplayName("dano(): min negativo lanza IllegalArgumentException")
    void testDanoMinNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder("Test").dano(-1, 20));
    }

    @Test
    @DisplayName("dano(): max <= min lanza IllegalArgumentException")
    void testDanoMaxMenorQueMin() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder("Test").dano(20, 10));
    }

    @Test
    @DisplayName("dano(): max igual a min lanza IllegalArgumentException")
    void testDanoMaxIgualQueMin() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersonajeBuilder("Test").dano(15, 15));
    }

    // ── Prueba parametrizada: distintos tipos de personaje ────────────────────

    @ParameterizedTest(name = "Tipo = {0}")
    @ValueSource(strings = {"Guerrero", "Mago", "Arquero", "Tanque", "Asesino"})
    @DisplayName("Distintos tipos de personaje se crean correctamente")
    void testTiposPersonaje(String tipo) {
        Personaje p = new PersonajeBuilder("Héroe").tipo(tipo).build();
        assertEquals(tipo, p.getTipo());
        assertTrue(p.estaVivo());
    }
}
