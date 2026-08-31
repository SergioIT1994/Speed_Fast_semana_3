package model;

public abstract class Pedido {

    protected int id;
    protected String direccion;
    protected double distanciaKm;
    protected boolean status;

    public Pedido() {
    }

    public Pedido(int id, String direccion, double distanciaKm) {
        this.id = id;
        this.direccion = direccion;
        this.distanciaKm = distanciaKm;

        this.status = false;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isCancelado() {
        return status;
    }

    public void setCancelado(boolean cancelado) {
        this.status = cancelado;
    }

    public abstract void mostrarInformacion();

    public abstract double calcularTiempoEntrega();

}
