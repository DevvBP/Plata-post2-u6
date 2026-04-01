package com.universidad.antipatrones;

public class DescuentoPremium implements EstrategiaDescuento {
    @Override
    public double calcular(Pedido pedido) {
        if (pedido.getTotal() > 500) {
            return 0.15;
        }
        return 0.05;
    }

    @Override
    public String getNombre() {
        return "PREMIUM";
    }
}