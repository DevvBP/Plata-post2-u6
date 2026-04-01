package com.universidad.antipatrones;

public class ProcesadorPedidos {
    public void procesarPedido(Pedido pedido) {
        double descuento = 0.0;
        
        if (pedido.getTipoCliente() != null) {
            if (pedido.getTipoCliente().equals("VIP")) {
                if (pedido.getTotal() > 1000) {
                    if (pedido.getCodigoPromo() != null) {
                        if (pedido.getCodigoPromo().equals("PROMO50")) {
                            if (!pedido.getId().isEmpty()) {
                                descuento = 0.50;
                            }
                        } else {
                            descuento = 0.20;
                        }
                    } else {
                        descuento = 0.20;
                    }
                } else {
                    descuento = 0.10;
                }
            } else if (pedido.getTipoCliente().equals("PREMIUM")) {
                if (pedido.getTotal() > 500) {
                    descuento = 0.15;
                } else {
                    descuento = 0.05;
                }
            } else if (pedido.getTipoCliente().equals("ESTANDAR")) {
                if (pedido.getTotal() > 200) {
                    descuento = 0.05;
                } else {
                    descuento = 0.0;
                }
            }
        }

        double totalFinal = pedido.getTotal() * (1 - descuento);
        System.out.println("Pedido " + pedido.getId() + " - Total original: " + pedido.getTotal() + 
                           " - Descuento: " + (descuento * 100) + "% - Total final: " + totalFinal);
    }
}