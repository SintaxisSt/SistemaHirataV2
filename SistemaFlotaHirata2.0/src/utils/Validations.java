// utils/Validations.java
package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Validations {
    
    public static boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
    
    public static boolean esNumeroPositivo(String numero) {
        try {
            int num = Integer.parseInt(numero);
            return num > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static boolean esNumeroNoNegativo(String numero) {
        try {
            int num = Integer.parseInt(numero);
            return num >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static boolean esPatente(String patente) {
        // Formato: ABC1234 o ABC-1234
        return patente != null && patente.matches("[A-Z]{3}[0-9]{3,4}");
    }
    
    public static boolean esFechaValida(String fecha) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate.parse(fecha, formatter);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public static LocalDate parseearFecha(String fecha) throws Exception {
        if (!esFechaValida(fecha)) {
            throw new IllegalArgumentException("Formato de fecha inválido. Usa YYYY-MM-DD");
        }
        return LocalDate.parse(fecha);
    }
    
    public static boolean esEmail(String email) {
        return email != null && email.matches("[A-Za-z0-9+_.-]+@(.+)$");
    }
}