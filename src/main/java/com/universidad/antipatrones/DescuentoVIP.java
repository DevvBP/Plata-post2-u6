package com.universidad.antipatrones;

public class DescuentoVIP implements EstrategiaDescuento {
    @Override
    public double calcular(Pedido pedido) {
        if (pedido.getTotal() > 1000) {
            if ("PROMO50".equals(pedido.getCodigoPromo())) {
                return 0.50;
            }
            return 0.20;
        }
        return 0.10;
    }

    @Override
    public String getNombre() {
        return "VIP";
    }
}