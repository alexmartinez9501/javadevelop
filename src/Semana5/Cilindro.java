package Semana5;

class Cilindro extends Circulo {

    // Atributo
    private double altura;

    // Constructor vacío
    public Cilindro() {
        super();
        altura = 0;
    }

    // Constructor con parámetros
    public Cilindro(double radio, double altura) {
        super(radio);
        this.altura = altura;
    }

    // Getter
    public double getAltura() {
        return altura;
    }

    // Setter
    public void setAltura(double altura) {
        this.altura = altura;
    }

    // Calcular área del cilindro
    @Override
    public double calcularArea() {
        return 2 * Math.PI * radio * (radio + altura);
    }

    // Calcular volumen
    public double calcularVolumen() {
        return Math.PI * radio * radio * altura;
    }

    // toString
    @Override
    public String toString() {
        return "Radio: " + radio + " Altura: " + altura;
    }
}
