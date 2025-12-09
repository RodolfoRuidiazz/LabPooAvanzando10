package model;

public class Reserva {
    private int id;
    private String cliente;
    private String fecha;
    private int duracionHoras;

    // Constructor
    public Reserva(int id, String cliente, String fecha, int duracionHoras) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = fecha;
        this.duracionHoras = duracionHoras;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    // Mostrar información
    public void mostrarInfo() {
        System.out.println("Reserva ID:" + id);
        System.out.println("Cliente:" + cliente);
        System.out.println("Fecha:" + fecha);
        System.out.println("Duración/horas/:" + duracionHoras);
        System.out.println("-");
    }
}
