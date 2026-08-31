package GestorPedido;

import model.Entregas;
import model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class GestorPedidos {

    private List<String> historial = new ArrayList<>();

    public void realizarDespacho(Pedido pedido, String nombreRepa) {

        if (pedido instanceof Entregas && !pedido.isCancelado()) {

            Entregas entrega = (Entregas) pedido;

            entrega.despacharPedido(nombreRepa);

            historial.add(
                    pedido.getClass().getSimpleName()
                            + " | ID Pedido: " + pedido.getId()
                            + " | Repartidor asignado: " + nombreRepa
            );
        }
    }

    public void cancelarDespacho(Entregas pedido) {
        pedido.cancelarPedido();
    }

    public void verHistorial(Entregas pedido) {
        pedido.verHistorial(historial);
    }
}