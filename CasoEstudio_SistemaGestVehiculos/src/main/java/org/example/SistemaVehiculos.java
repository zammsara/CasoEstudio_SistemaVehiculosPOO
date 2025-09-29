package org.example;

import modelos.ClasesHeredan.Automovil;
import modelos.ClasesHeredan.Bicicleta;
import modelos.ClasesHeredan.Motocicleta;
import modelos.Interfaces.Combustible;
import modelos.Interfaces.Mantenimiento;
import modelos.Vehiculo;

public class SistemaVehiculos {
    public static void main(String[] args) {
        //Creamos distintos vehiculos para probar
        Vehiculo [] vehiculos = {
                new Automovil("Volkswagen", "Beetle", 1972, 15.0),
                new Bicicleta("Schwinn", "Predator", 1985, 5),
                new Motocicleta("Honda", "CB750", 1970, 750, 5.0)
        };

        //Llamamos al metodo procesarVehiculos, para procesar todos los vehiculos
        procesarVehiculos(vehiculos);
    }

    //Polimorfirsmo avanzado
    public static void procesarVehiculos(Vehiculo[] vehiculos) {
        for (Vehiculo v : vehiculos) {
            System.out.println("-------------------- Procesando vehículo --------------------");

            //Polimorfismo: se llama a los metodos y se implementan diferente segun la clase
            v.mover();
            System.out.println(v.obtenerDetalles());

            // Verificamos si el vehículo implementa la interfaz Combustible
            if (v instanceof Combustible) { //recordemos: instanceof revisa si el objeto cumple la interfaz
                Combustible c =  (Combustible) v;
                System.out.println("Nivel de combustible: " + c.obtenerNivelCombustible() + " litros");

                c.recargarCombustible();
                System.out.println("Nivel de combustible después de recargar: " + c.obtenerNivelCombustible() + " litros");
            }

            System.out.println(); //espacio para separar la salida de cada vehículo
        }

    }
}