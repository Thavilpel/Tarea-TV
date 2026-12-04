
package com.mycompany.tarea.tv;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrianguloTest {

    @Test
    public void testGetBase() {
        Triangulo t = new Triangulo(6, 4, 5, 5);
        assertEquals(6, t.getBase());
    }

    @Test
    public void testSetBase() {
        Triangulo t = new Triangulo(6, 4, 5, 5);
        t.setBase(8);
        assertEquals(8, t.getBase());
    }

    @Test
    public void testGetAltura() {
        Triangulo t = new Triangulo(6, 4, 5, 5);
        assertEquals(4, t.getAltura());
    }

    @Test
    public void testSetAltura() {
        Triangulo t = new Triangulo(6, 4, 5, 5);
        t.setAltura(10);
        assertEquals(10, t.getAltura());
    }

    @Test
    public void testCalcularArea() {
        Triangulo t = new Triangulo(6, 4, 5, 5);
        assertEquals(12, t.calcularArea());
    }

    @Test
    public void testCalcularPerimetro() {
        Triangulo t = new Triangulo(6, 4, 5, 5);
        assertEquals(16, t.calcularPerimetro());
    }
}
