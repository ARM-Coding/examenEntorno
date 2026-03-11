package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GestorSuscripcionesTest {

	@Test
	void calcularCostoTest() {
		GestorSuscripciones gs = new GestorSuscripciones();
		
		/*
		 * Comprobamos que cada tier paga lo que debe cada mes en base a la diferencia
		 */
		assertEquals(40, gs.calcularCosto("basico", 4, false));
		assertEquals(60, gs.calcularCosto("premium", 4, false));
		
		/*
		 * Comprobamos que el descuento de la promo funciona correctamente
		 */
		assertEquals(20, gs.calcularCosto("basico", 4, true));
		assertEquals(40, gs.calcularCosto("premium", 4, true));
		
		/*
		 * Comprobamos que el límite inferior máximo sea 0
		 */
		assertEquals(0, gs.calcularCosto("basico", 1, true));
		assertEquals(0, gs.calcularCosto("premium", 1, true));
		
		/*
		 * Comprobamos que el descuento del 10% cuando se ha estado suscrito por 12 meses o más
		 * funciona correctamente
		 */
		assertEquals(108, gs.calcularCosto("basico", 12, false));
		assertEquals(162, gs.calcularCosto("premium", 12, false));
		assertEquals(126, gs.calcularCosto("basico", 14, false));
		assertEquals(189, gs.calcularCosto("premium", 14, false));
		
		/*
		 * Comprobamos que realice los cálculos con el valor por defecto (10€)
		 * en caso de que el plan elegido no exista previamente.
		 */
		assertEquals(40, gs.calcularCosto("test", 4, false));
		
	}
	
	@Test
	void puedeVerEstrenoTest() {
		GestorSuscripciones gs = new GestorSuscripciones();
		
		/*
		 * Comprobamos que los usuarios premium puedan ver los estrenos siempre
		 */
		assertTrue(gs.puedeVerEstreno("premium", 0));
		assertTrue(gs.puedeVerEstreno("premium", 1));
		assertTrue(gs.puedeVerEstreno("premium", 15));
		assertTrue(gs.puedeVerEstreno("premium", 30));
		assertTrue(gs.puedeVerEstreno("premium", 31));
		
		/*
		 * Comprobamos que los usuarios basicos puedan ver los estrenos si llevan 30 o más días
		 */
		assertFalse(gs.puedeVerEstreno("basico", 0));
		assertFalse(gs.puedeVerEstreno("basico", 1));
		assertFalse(gs.puedeVerEstreno("basico", 15));
		assertTrue(gs.puedeVerEstreno("basico", 30));
		assertTrue(gs.puedeVerEstreno("basico", 31));
		
		/*
		 * Comprobamos que si el usuario no tiene un plan básico,
		 * nunca pueda ver los estrenos
		 */
		assertFalse(gs.puedeVerEstreno("test", 0));
		assertFalse(gs.puedeVerEstreno("test", 1));
		assertFalse(gs.puedeVerEstreno("test", 15));
		assertFalse(gs.puedeVerEstreno("test", 30));
		assertFalse(gs.puedeVerEstreno("test", 31));
		
	}
	
	@Test
	void cambiarPlanTest() {
		GestorSuscripciones gs = new GestorSuscripciones();
		
		/*
		 * Comprobamos que si el usuario tiene un plan básico, y mejora al premium, puede hacerlo.
		 * El usuario no puede cambiar de plan premium al básico.
		 */
		assertTrue(gs.cambiarPlan("basico", "premium", 0));
		assertFalse(gs.cambiarPlan("premium", "básico", 0));
		
		/*
		 * Nos aseguramos que independientemente de los planes,
		 * el usuario no pueda cambiarse si tiene saldo pendiente.
		 */
		assertFalse(gs.cambiarPlan("basico", "premium", 10));
		assertFalse(gs.cambiarPlan("premium", "básico", 10));
		assertFalse(gs.cambiarPlan("test", "test", 10));
		
		/*
		 * Si los planes no existen, no puede cambiarse.
		 */
		assertFalse(gs.cambiarPlan("test", "test", 0));
		assertFalse(gs.cambiarPlan("test", "premium", 0));
		assertFalse(gs.cambiarPlan("premium", "test", 0));
		assertFalse(gs.cambiarPlan("test", "basico", 0));
		assertFalse(gs.cambiarPlan("basico", "test", 0));
		
	}

}
