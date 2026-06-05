package Semana5;

import com.sun.source.tree.ReturnTree;

public class Circulo {
    protected double radio;

    public Circulo(){
        radio=0;
    }
    public Circulo(double radio){
        this.radio = radio;
    }

    public double getRadio(){
        return radio;
    }
    public void setRadio(double radio){
        this.radio = radio;
    }

    public double calcularArea(){
        return Math.PI * radio * radio;
    }

    // Calcular área del cilindro
    public double calcularLongitud(){
        return 2*Math.PI * radio;
    };

    public  String toString (){
        return "Radio: " + radio;
    }

    }

