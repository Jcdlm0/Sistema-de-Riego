/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase CatalogoDispositivos
 */
// CatalogoDispositivos.java
import java.util.*;

public class CatalogoDispositivos {
    private List<Dispositivo> dispositivos;
    
    public CatalogoDispositivos() {
        this.dispositivos = new ArrayList<>();
    }
    
    public void agregarDispositivo(Dispositivo dispositivo) {
        dispositivos.add(dispositivo);
    }
    
    public List<Dispositivo> listarTodos() {
        return new ArrayList<>(dispositivos);
    }
    
    public Dispositivo buscarPorId(String id) {
        for (Dispositivo dispositivo : dispositivos) {
            if (dispositivo.getId().equals(id)) {
                return dispositivo;
            }
        }
        return null;
    }
    
    public List<Dispositivo> buscarPorNombre(String nombre) {
        List<Dispositivo> resultado = new ArrayList<>();
        for (Dispositivo dispositivo : dispositivos) {
            if (dispositivo.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(dispositivo);
            }
        }
        return resultado;
    }
    
    public List<Dispositivo> ordenarPorConsumo() {
        List<Dispositivo> ordenados = new ArrayList<>(dispositivos);
        Collections.sort(ordenados);
        return ordenados;
    }
}