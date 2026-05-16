package Src.decorator;

import Src.Builder.PersonajeBuilder;
import Src.Decorator.EscudoDecorator;
import Src.Decorator.FuegoDecorator;
import Src.Modelo.IPersonaje;
import Src.Modelo.Personaje;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para los Decorators usando Mockito.
 *
 * Mockito permite reemplazar dependencias reales por "mocks" controlados,
 * verificando que los decorators llaman exactamente los métodos correctos.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Decorators — pruebas unitarias con Mockito")
class DecoratorTest {

    // ── EscudoDecorator ───────────────────────────────────────────────────────

    @Test
    @DisplayName("EscudoDecorator: reduce 5 puntos al daño recibido")
    void testEscudoReduceDano() {
        Personaje base = new PersonajeBuilder("Tanque").vida(100).build();
        EscudoDecorator tanque = new EscudoDecorator(base);

        tanque.recibirDano(20);

        // Con escudo: 20 - 5 = 15 de daño real → vida = 85
        assertEquals(85, tanque.getPuntosDeVida());
    }

    @Test
    @DisplayName("EscudoDecorator: daño menor a 5 no genera daño negativo")
    void testEscudoDanoBajo() {
        Personaje base = new PersonajeBuilder("Tanque").vida(100).build();
        EscudoDecorator tanque = new EscudoDecorator(base);

        tanque.recibirDano(3);  // 3 - 5 = -2 → debe quedar en 0 de daño extra

        assertEquals(100, tanque.getPuntosDeVida());
    }

    @Test
    @DisplayName("EscudoDecorator: delega atacar() al personaje base (Mockito)")
    void testEscudoDelegaAtaque() {
        IPersonaje mock = mock(IPersonaje.class);
        IPersonaje oponente = mock(IPersonaje.class);

        EscudoDecorator tanque = new EscudoDecorator(mock);
        tanque.atacar(oponente);

        // Verificamos que el ataque fue delegado exactamente una vez al base
        verify(mock, times(1)).atacar(oponente);
    }

    @Test
    @DisplayName("EscudoDecorator: getNombre() delega al personaje base (Mockito)")
    void testEscudoNombre() {
        IPersonaje mock = mock(IPersonaje.class);
        when(mock.getNombre()).thenReturn("Aquiles");

        EscudoDecorator tanque = new EscudoDecorator(mock);

        assertEquals("Aquiles", tanque.getNombre());
        verify(mock, times(1)).getNombre();
    }

    // ── FuegoDecorator ────────────────────────────────────────────────────────

    @Test
    @DisplayName("FuegoDecorator: causa daño extra al oponente (entre 5 y 14)")
    void testFuegoCausaDanoExtra() {
        Personaje base    = new PersonajeBuilder("Mago").build();
        Personaje oponente = new PersonajeBuilder("Rival").vida(1000).build();

        FuegoDecorator mago = new FuegoDecorator(base);
        mago.atacar(oponente);

        int danoTotal = 1000 - oponente.getPuntosDeVida();
        // Daño base [10-30] + daño fuego [5-14] = [15-44]
        assertTrue(danoTotal >= 15 && danoTotal <= 44,
                "Daño total con fuego fuera de rango [15-44]: " + danoTotal);
    }

    @Test
    @DisplayName("FuegoDecorator: llama atacar() del base Y aplica daño extra (Mockito)")
    void testFuegoDelegaYAtacaExtra() {
        IPersonaje mockBase   = mock(IPersonaje.class);
        IPersonaje mockOponente = mock(IPersonaje.class);
        when(mockOponente.estaVivo()).thenReturn(true);

        FuegoDecorator mago = new FuegoDecorator(mockBase);
        mago.atacar(mockOponente);

        // Debe haber llamado atacar() del base
        verify(mockBase, times(1)).atacar(mockOponente);
        // Y recibirDano() del oponente una vez extra (daño de fuego)
        verify(mockOponente, times(1)).recibirDano(anyInt());
    }

    // ── Combinación Builder + Decorator ──────────────────────────────────────

    @Test
    @DisplayName("Builder + Decorator: personaje construido y decorado funciona correctamente")
    void testBuilderConDecorator() {
        Personaje mago = new PersonajeBuilder("Gandalf")
                .tipo("Mago")
                .vida(80)
                .dano(5, 10)
                .build();

        IPersonaje magoConFuego = new FuegoDecorator(new EscudoDecorator(mago));

        // Sigue vivo y tiene el nombre correcto tras apilar decoradores
        assertTrue(magoConFuego.estaVivo());
        assertEquals("Gandalf", magoConFuego.getNombre());
        assertEquals(80, magoConFuego.getPuntosDeVida());
    }
}
