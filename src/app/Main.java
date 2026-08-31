package app;

import GestorPedido.GestorPedidos;
import model.*;

public class Main {

    public static void main(String[] args) {

        PedidoComida pedido1 = new PedidoComida(
                1, "Las Gondolas 123", 5);

        PedidoEncomienda pedido2 = new PedidoEncomienda(
                2, "Las Camelias 155", 7);

        PedidoExpress pedido3 = new PedidoExpress(
                3, "Av. El Peral 7000", 2);

        PedidoExpress pedido4 = new PedidoExpress(
                4, "Villa Molienda 222, La Florida", 10);

        PedidoComida pedido5 = new PedidoComida(
                5, "Marcos Torres 14789, La Florida", 11);

        Pedido[] pedidos = {
                pedido1,
                pedido2,
                pedido3,
                pedido4,
                pedido5
        };

        GestorPedidos gestorPedidos = new GestorPedidos();


        gestorPedidos.cancelarDespacho(pedido4);


        System.out.println("========== PEDIDOS ==========");


        for (Pedido pedido : pedidos) {

            if (!pedido.isCancelado()) {

                pedido.mostrarInformacion();

                if (pedido == pedido1) {
                    gestorPedidos.realizarDespacho(
                            pedido1, "Juan Perez");
                }

                if (pedido == pedido2) {
                    gestorPedidos.realizarDespacho(
                            pedido2, "Juancho Gonzalez");
                }

                if (pedido == pedido3) {
                    gestorPedidos.realizarDespacho(
                            pedido3, "Sebastian Miraflores");
                }

                if (pedido == pedido5) {
                    gestorPedidos.realizarDespacho(
                            pedido5, "Melquiades Sanderson");
                }

                System.out.println();
            }
        }


        gestorPedidos.verHistorial(pedido1);
    }
}