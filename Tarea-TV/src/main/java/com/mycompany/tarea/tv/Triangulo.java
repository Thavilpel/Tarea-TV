
package com.mycompany.tarea.tv;

/**
 * Implementación de la figura geométrica Triangulo.
 * @author Thalia
 */
public class Triangulo implements Figura {

    private double base;
    private double altura;
    private double lado2;
    private double lado3;

    public Triangulo(double base, double altura,
                     double lado2, double lado3) {
        this.base = base;
        this.altura = altura;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return base + lado2 + lado3;
    }
}
