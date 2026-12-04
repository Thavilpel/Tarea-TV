
package com.mycompany.tarea.tv;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CirculoTest {

    @Test
    public void testGetRadio() {
        Circulo c = new Circulo(5);
        assertEquals(5, c.getRadio());
    }

    @Test
    public void testSetRadio() {
        Circulo c = new Circulo(5);
        c.setRadio(8);
        assertEquals(8, c.getRadio());
    }

    @Test
    public void testCalcularArea() {
        Circulo c = new Circulo(5);
        assertEquals(Math.PI * 25, c.calcularArea(), 0.0001);
    }

    @Test
    public void testCalcularPerimetro() {
        Circulo c = new Circulo(5);
        assertEquals(2 * Math.PI * 5,
                c.calcularPerimetro(), 0.0001);
    }

    @Test
    public void testToString() {
        Circulo c = new Circulo(5);
        assertEquals("Circulo{radio=5.0}", c.toString());
    }
}
