package entidades;

public class Modelo {
    public double sumar(double n1, double n2){
        return n1 + n2;
    }
    public double restar(double n1, double n2){
        return n1 - n2;
    }
    public double multiplicar(double n1, double n2){
        return n1 * n2;
    }
    public double dividir(double n1, double n2) {
        if (n2 == 0) {
            throw new IllegalArgumentException("No se puede dividir por cero");
        } else {
            return n1 / n2;
        }
    }
}
