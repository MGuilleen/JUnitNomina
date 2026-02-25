package edu.junitnominas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class inicioTest {

	@Test
	void valoresmenor0() {
		Inicio i = new Inicio();
		assertEquals(-1, i.calcularSalarioNeto(-1,5,89));
		assertEquals(-1, i.calcularSalarioNeto(1500,-1,89));
		assertEquals(-1, i.calcularSalarioNeto(1500,5,-1));
	}
	@Test
	void horasextramas10() {
		Inicio i = new Inicio();
		assertEquals(3803.75, i.calcularSalarioNeto(25,83,18));
		assertEquals(48.6, i.calcularSalarioNeto(54,0,0));
		assertEquals(6035, i.calcularSalarioNeto(3000,76,89));
}
}