package com.universidad.antipatrones;

public class ComandoProcesarPedido implements ComandoPedido {
    private Pedido pedido;
    private EstrategiaDescuento estrategia;

    public ComandoProcesarPedido(Pedido pedido, EstrategiaDescuento estrategia) {
        this.pedido = pedido;
        this.estrategia = estrategia;
    }

    @Override
    public void ejecutar() {
        double descuento = estrategia != null ? estrategia.calcular(pedido) : 0.0;
        double totalFinal = pedido.getTotal() * (1 - descuento);
        System.out.println("Pedido " + pedido.getId() + " - Total original: " + pedido.getTotal() + 
                           " - Descuento: " + (descuento * 100) + "% - Total final: " + totalFinal);
    }
}