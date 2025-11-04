/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase DronRiego
 */
public class DronRiego extends Dispositivo implements Medible, Accionable, Registrable {
    private boolean valvulaAbierta;
    
    public DronRiego(String id, String nombre, double consumoElectrico) {
        super(id, nombre, consumoElectrico);
        this.valvulaAbierta = false;
    }
    
    @Override
    public double medir() {
        return valvulaAbierta ? 1.0 : 0.0;
    }
    
    @Override
    public void ejecutarAccion() {
        valvulaAbierta = !valvulaAbierta;
    }
    
    @Override
    public String registrarDatos() {
        return String.format("DronRiego - Válvula: %s", valvulaAbierta ? "Abierta" : "Cerrada");
    }
    
    @Override
    public String toString() {
        return super.toString() + " | " + registrarDatos();
    }
}