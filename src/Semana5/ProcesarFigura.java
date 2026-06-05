package Semana5;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ProcesarFigura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do{
            System.out.println("=====Menu=====");
            System.out.println("1.Procesar Circulo ");
            System.out.println("2.Procesar Cilindro");
            System.out.println("0.SALIR");
            System.out.println("Ingresar una opcion: ");

        opcion = sc.nextInt();

        switch (opcion){
            case 1:
                procesarCirculo();
                break;
            case 2:
                procesarCilindro();
                break;
            case 0 :
                System.out.println("Programa Finalizado");
                break;

            default:
                System.out.println("Oopcion Incorrecta");
        }
        } while (opcion !=0);
    }

    public static void procesarCirculo(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese Radio: ");
        double radio = sc.nextDouble();

        Circulo c = new Circulo(radio);
        System.out.println(c.toString());
        System.out.println("Area: "+ c.calcularArea());
        System.out.println("Longitud: " + c.calcularLongitud());
    }

    public static void procesarCilindro(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa Radio: ");
        double radio = sc.nextDouble();

        System.out.print("Ingrese Altura; ");
        double altura = sc.nextDouble();

        Cilindro c = new Cilindro(radio,altura);

        System.out.println(c.toString());
        System.out.println("Area: " + c.calcularArea());
        System.out.println("Volumen: " + c.calcularVolumen());

    }
}

