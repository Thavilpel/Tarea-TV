
package com.mycompany.tarea.tv;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase que implementa las pruebas para Cuadrado.java
 * @author Thalia
 */
public class CuadradoTest {

    @Test
    public void testGetLado() {
        Cuadrado c = new Cuadrado(5);
        assertEquals(5, c.getLado());
    }

    @Test
    public void testSetLado() {
        Cuadrado c = new Cuadrado(5);
        c.setLado(8);
        assertEquals(8, c.getLado());
    }

    @Test
    public void testCalcularArea() {
        Cuadrado c = new Cuadrado(5);
        assertEquals(25.0, c.calcularArea());
    }

    @Test
    public void testCalcularPerimetro() {
        Cuadrado c = new Cuadrado(5);
        assertEquals(20.0, c.calcularPerimetro());
    }

    @Test
    public void testToString() {
        Cuadrado c = new Cuadrado(5);
        assertEquals("Cuadrado{lado=5}", c.toString());
    }
}
