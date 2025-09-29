package modelos.ClasesHeredan;

import modelos.Interfaces.Combustible;
import modelos.Interfaces.Mantenimiento;
import modelos.Vehiculo;

public class Motocicleta extends Vehiculo implements Combustible, Mantenimiento {
    private int cilindrada;
    private double nivelCombustible; //cantidad actual de combustible en litros

    //Constructor
    public Motocicleta(String marca, String modelo, int anio, int cilindrada, double nivelCombustible) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
        this.nivelCombustible = nivelCombustible;
    }

    //sobreescribimos el metodo mover, para incluir el nuevo atributo: cilindrada
    @Override
    public void mover() {
        System.out.println("La motocicleta " + marca + " " + modelo+ ", está acelerando con " + cilindrada + "cc.");
    }

    //sobreescribimos el metodo obtenerDetalle para incluir la cilindrada
    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + ", Cillindrada: " + cilindrada + "cc";
    }

    //implementamos y sobreescribimos los metodos de la interfaz, para adecuarlos a las caracteriticas
    // de esta clase

    @Override
    public void recargarCombustible() {
        nivelCombustible = 21.0;
        System.out.println("La motocicleta " + marca + " " + modelo + " ha sido recargada con " + nivelCombustible + " litros de combustible.");
    }

    @Override
    public double obtenerNivelCombustible() {
        return nivelCombustible;
    }

    //implementando el metodo de Mantenimiento
    @Override
    public void realizarMantenimiento() {
        System.out.println("Cambiando aceite de la motocicleta");
    }
}
