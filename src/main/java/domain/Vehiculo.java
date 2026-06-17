package domain;

public class Vehiculo {
    private int id;
    private String matricula;
    private String marca;
    private String modelo;
    private int idCliente;

}

    public Vehiculo() {
    }

    public Vehiculo(int id, String matricula, String marca, String modelo, int idCliente) {
        this.id = id;
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.idCliente = idCliente;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
}