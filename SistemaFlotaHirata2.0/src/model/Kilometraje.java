// model/Kmilometraje.java (NUEVO MODELO PARA REGISTRAR INCREMENTOS)
package model;

import java.time.LocalDateTime;

public class Kilometraje {
    private int id;
    private int camionId;
    private int kmAgregados;
    private int kmTotal;
    private LocalDateTime fechaRegistro;

    public Kilometraje() {}

    public Kilometraje(int camionId, int kmAgregados, int kmTotal) {
        this.camionId = camionId;
        this.kmAgregados = kmAgregados;
        this.kmTotal = kmTotal;
        this.fechaRegistro = LocalDateTime.now();
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCamionId() {
        return camionId;
    }

    public void setCamionId(int camionId) {
        this.camionId = camionId;
    }

    public int getKmAgregados() {
        return kmAgregados;
    }

    public void setKmAgregados(int kmAgregados) {
        this.kmAgregados = kmAgregados;
    }

    public int getKmTotal() {
        return kmTotal;
    }

    public void setKmTotal(int kmTotal) {
        this.kmTotal = kmTotal;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Km: " + kmAgregados + " (Total: " + kmTotal + ")";
    }
}