package com.universidad.antipatrones;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Pedido> pedidos = Arrays.asList(
            new Pedido("P001", "VIP", 1500.0, "PROMO50"),
            new Pedido("P002", "VIP", 800.0, null),
            new Pedido("P003", "PREMIUM", 600.0, null),
            new Pedido("P004", "ESTANDAR", 250.0, null),
            new Pedido("P005", "ESTANDAR", 100.0, null)
        );

        ProcesadorPedidos procesador = new ProcesadorPedidos();
        for (Pedido pedido : pedidos) {
            procesador.procesarPedido(pedido);
        }
    }
}