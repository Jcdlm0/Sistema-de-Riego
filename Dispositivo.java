/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase Dispostivo
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {
    private String id;
    private String nombre;
    private double consumoElectrico;
    
    public Dispositivo(String id, String nombre, double consumoElectrico) {
        this.id = id;
        this.nombre = nombre;
        this.consumoElectrico = consumoElectrico;
    }
    
    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getConsumoElectrico() { return consumoElectrico; }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Consumo: %.2f kW", 
                           id, nombre, consumoElectrico);
    }
    
    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dispositivo that = (Dispositivo) obj;
        return id.equals(that.id);
    }
}