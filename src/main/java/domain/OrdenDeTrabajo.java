package domain;

public class OrdenDeTrabajo {
    private int id;
    private String descripcionAveria;
    private String estado;
    private int idVehiculo;

    public OrdenDeTrabajo() {
    }

    public OrdenDeTrabajo(int id, String descripcionAveria, String estado, int idVehiculo) {
        this.id = id;
        this.descripcionAveria = descripcionAveria;
        this.estado = estado;
        this.idVehiculo = idVehiculo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDescripcionAveria() { return descripcionAveria; }
    public void setDescripcionAveria(String descripcionAveria) { this.descripcionAveria = descripcionAveria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }
}