/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase EstacionMeteorologica
 */
public class EstacionMeteorologica extends Dispositivo implements Medible, Registrable {
    private double temperatura;
    
    public EstacionMeteorologica(String id, String nombre, double consumoElectrico, double temperatura) {
        super(id, nombre, consumoElectrico);
        this.temperatura = temperatura;
    }
    
    @Override
    public double medir() {
        return temperatura;
    }
    
    @Override
    public String registrarDatos() {
        return String.format("EstacionMeteo - Temperatura: %.2f°C", temperatura);
    }
    
    @Override
    public String toString() {
        return super.toString() + " | " + registrarDatos();
    }
}