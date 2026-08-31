package model;

import java.util.List;

public class PedidoEncomienda extends Pedido implements Entregas {

    public PedidoEncomienda() {
    }

    public PedidoEncomienda(int id, String direccion, double distanciaKm) {
        super(id, direccion, distanciaKm);
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("======Pedido de Encomienda======");
        System.out.println("ID Pedido: " + getId());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Distancia Repartidor: " + getDistanciaKm() + " Km");
        System.out.println("Tiempo estimado de entrega: "
                + calcularTiempoEntrega() + " Minutos");
    }

    @Override
    public void despacharPedido(String nombreRepa) {
        System.out.println("Pedido asignado a: " + nombreRepa);
        System.out.println("Pedido despachado");
    }

    @Override
    public void cancelarPedido() {
        setCancelado(true);

        System.out.println("========== PEDIDO CANCELADO ==========");
        System.out.println("------------------------------------------");
        System.out.println("ID Pedido: " + getId());
        System.out.println("------------------------------------------");
    }

    @Override
    public void verHistorial(List<String> historial) {

        System.out.println();
        System.out.println("========== HISTORIAL DE PEDIDOS ==========");

        for (String r : historial) {
            System.out.println("------------------------------------------");
            System.out.println(r);
        }

        System.out.println("------------------------------------------");
    }

    @Override
    public double calcularTiempoEntrega() {
        int tiempoEntrega = 30;
        return tiempoEntrega + (2 - distanciaKm);
    }
}