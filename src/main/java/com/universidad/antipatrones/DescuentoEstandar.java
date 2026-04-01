package com.universidad.antipatrones;

public class DescuentoEstandar implements EstrategiaDescuento {
    @Override
    public double calcular(Pedido pedido) {
        if (pedido.getTotal() > 200) {
            return 0.05;
        }
        return 0.0;
    }

    @Override
    public String getNombre() {
        return "ESTANDAR";
    }
}