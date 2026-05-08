// model/Mantenimiento.java
package model;

import java.time.LocalDate;

public class Mantenimiento {
    private int id;
    private int camionId;
    private String tipo;
    private String descripcion;
    private LocalDate fecha;

    public Mantenimiento() {}

    public Mantenimiento(int camionId, String tipo, String descripcion) {
        this.camionId = camionId;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = LocalDate.now();
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCamionId() { return camionId; }
    public void setCamionId(int camionId) { this.camionId = camionId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}