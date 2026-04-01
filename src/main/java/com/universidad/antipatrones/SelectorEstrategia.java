package com.universidad.antipatrones;

import java.util.HashMap;
import java.util.Map;

public class SelectorEstrategia {
    private Map<String, EstrategiaDescuento> estrategias = new HashMap<>();

    public SelectorEstrategia() {
        estrategias.put("VIP", new DescuentoVIP());
        estrategias.put("PREMIUM", new DescuentoPremium());
        estrategias.put("ESTANDAR", new DescuentoEstandar());
    }

    public EstrategiaDescuento obtenerEstrategia(String tipoCliente) {
        return estrategias.getOrDefault(tipoCliente, new DescuentoEstandar());
    }
}