// model/MantenimientoEquipo.java
package model;

import java.time.LocalDate;

public class MantenimientoEquipo {
    private int id;
    private int equipoId;
    private String tipo;
    private String descripcion;
    private LocalDate fecha;
    private String estado;

    public MantenimientoEquipo() {}

    public MantenimientoEquipo(int equipoId, String tipo, String descripcion, LocalDate fecha) {
        this.equipoId = equipoId;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = "pendiente";
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEquipoId() { return equipoId; }
    public void setEquipoId(int equipoId) { this.equipoId = equipoId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}