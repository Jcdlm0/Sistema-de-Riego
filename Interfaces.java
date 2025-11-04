/*
 CC2008 – POO
 31/10/2025
 Autor: Julio César de León Molina
 Descripción: Sistema de Riego 
 Clase Interfaces
 */
public interface Medible {
    double medir();
}

public interface Accionable {
    void ejecutarAccion();
}

public interface Registrable {
    String registrarDatos();
}