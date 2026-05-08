// model/Software.java
package model;

import java.time.LocalDate;

public class Software {
    private int id;
    private int equipoId;
    private String nombre;
    private String version;
    private LocalDate fechaInstalacion;

    public Software() {}

    public Software(int equipoId, String nombre, String version) {
        this.equipoId = equipoId;
        this.nombre = nombre;
        this.version = version;
        this.fechaInstalacion = LocalDate.now();
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEquipoId() { return equipoId; }
    public void setEquipoId(int equipoId) { this.equipoId = equipoId; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public LocalDate getFechaInstalacion() { return fechaInstalacion; }
    public void setFechaInstalacion(LocalDate fechaInstalacion) { this.fechaInstalacion = fechaInstalacion; }
}