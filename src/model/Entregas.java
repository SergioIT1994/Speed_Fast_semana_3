package model;

import java.util.List;

public interface Entregas {

    void despacharPedido(String nombreRepa);

    void cancelarPedido();

    void verHistorial(List<String> historial);
}