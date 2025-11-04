/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase SensorSuelo
 */
public class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private double humedad;
    
    public SensorSuelo(String id, String nombre, double consumoElectrico, double humedad) {
        super(id, nombre, consumoElectrico);
        this.humedad = humedad;
    }
    
    @Override
    public double medir() {
        return humedad;
    }
    
    @Override
    public String registrarDatos() {
        return String.format("SensorSuelo - Humedad: %.2f%%", humedad);
    }
    
    @Override
    public String toString() {
        return super.toString() + " | " + registrarDatos();
    }
}