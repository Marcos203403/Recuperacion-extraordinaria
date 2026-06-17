package application.dto;

public class OrdenDeTrabajoDTO {

    private int id;
    private String descripcionAveria;
    private String estado;

    public OrdenDeTrabajoDTO() {
    }

    public OrdenDeTrabajoDTO(int id, String descripcionAveria, String estado) {
        this.id = id;
        this.descripcionAveria = descripcionAveria;
        this.estado = estado;
    }



    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDescripcionAveria() { return descripcionAveria; }
    public void setDescripcionAveria(String descripcionAveria) { this.descripcionAveria = descripcionAveria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}

