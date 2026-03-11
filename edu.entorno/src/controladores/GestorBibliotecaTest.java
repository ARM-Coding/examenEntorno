package controladores;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Array;

import org.junit.jupiter.api.Test;

class GestorBibliotecaTest {

	@Test
	void getStockTest() {
		GestorBiblioteca gb = new GestorBiblioteca(50);
		
		// Comprobamos que nos devuelve el stock correcto de libros
		assertEquals(50, gb.getStock());
	}
	
	@Test
	void prestarLibroTest() {
		GestorBiblioteca gb = new GestorBiblioteca(50);
		
		// Esperamos True cuando tenemos stock positivo y prestamos un libro
		assertTrue(gb.prestarLibro());
		
		// Comprobamos que el stock se reduce al prestar un libro
		assertEquals(49, gb.getStock());
		
		GestorBiblioteca gb2 = new GestorBiblioteca(1);
		
		// Esperamos que todavía podamos prestar un libro (True) con un stock de 1, y que el stock se reduzca a 0
		assertTrue(gb2.prestarLibro());
		assertEquals(0, gb2.getStock());
		
		GestorBiblioteca gb3 = new GestorBiblioteca(0);
		
		/*
		 * Esperamos no poder prestar un libro (False) cuando el stock está a 0,
		 * comprobando que el stock se mantiene en efecto a 0
		 */
		assertFalse(gb3.prestarLibro());
		assertEquals(0, gb3.getStock());
	}
	
	@Test
	void devolverLibroTest() {
		GestorBiblioteca gb = new GestorBiblioteca(50);
		
		/*
		 * Comprobamos que si no hay días de retraso, o se devuelve antes de tiempo,
		 * e independientemente de si el usuario es Socio o no, la multa sea 0.
		 * A su vez, comprobamos que el stock haya aumentado como se espera.
		 */
		assertEquals(0, gb.devolverLibro(0, false));
		assertEquals(0, gb.devolverLibro(0, true));
		assertEquals(0, gb.devolverLibro(-1, false));
		assertEquals(0, gb.devolverLibro(-1, true));
		assertEquals(54, gb.getStock());
		
		/*
		 * Comprobamos que si los días de retraso son mayores a 0 e inferiores o iguales 10,
		 * la multa se calcule correctamente.
		 * Adicionalmente, si el usuario es Socio, se le debería aplicar un descuento del 10%.
		 */
		assertEquals(0.50, gb.devolverLibro(1, false));
		assertEquals(0.45, gb.devolverLibro(1, true));
		assertEquals(2.50, gb.devolverLibro(5, false));
		assertEquals(2.25, gb.devolverLibro(5, true));
		assertEquals(5.00, gb.devolverLibro(10, false));
		assertEquals(4.50, gb.devolverLibro(10, true));
		
		/*
		 * Comprobamos que la penalización extra de 5€ cuando el retraso supera los 10
		 * se aplica correctamente cuando se cumplen las condiciones.
		 */
		assertEquals(10.50, gb.devolverLibro(11, false));
		assertEquals(9.45, gb.devolverLibro(11, true));
		assertEquals(35, gb.devolverLibro(60, false));
		assertEquals(31.5, gb.devolverLibro(60, true));
		
	}
	
	@Test
	void devolverLoteTest() {
		GestorBiblioteca gb = new GestorBiblioteca(50);
		
		/*
		 * Comprobamos que el método devuelve 0 si el array es nulo o tiene longitud 0
		 */
		int[] test = {};						
		assertEquals(0.00, gb.devolverLote(null, false));
		assertEquals(0.00, gb.devolverLote(test, false));
		
		/*
		 * Comprobamos que el método calcula la multa indivdual de cada libro y las suma correctamente
		 */
		int[] test2 = {2, 5, 3};
		assertEquals(5, gb.devolverLote(test2, false));
		
		/*
		 * Comprobamos que la """bonificación masiva""" funcione correctamente cuando se cumplen las condiciones
		 */
		int[] test3 = {2, 5, 3, 7, 4};
		int[] test4 = {2, 5, 3, 7, 4, 1};
		assertEquals(8.5, gb.devolverLote(test3, false));
		assertEquals(9, gb.devolverLote(test4, false));
	}

}
