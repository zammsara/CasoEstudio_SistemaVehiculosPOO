package modelos;

public abstract class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;

    //Constructor
    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    //Metodo abstracto que debe ser implementado por las subclases
    public abstract void mover();

    // Metodo que puede ser sobrescrito
    public String obtenerDetalles() {
        return "Marca: " + marca + ", Modelo: " + modelo + ", Año: " + anio;
    }


}
