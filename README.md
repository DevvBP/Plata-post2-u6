# Laboratorio: Refactorizar un Sistema de Pedidos

## Descripción
Este repositorio demuestra la refactorización de un componente "Spaghetti Code" hacia un diseño más limpio aplicando los patrones **Strategy** y **Command**.

## Análisis de Refactorización

### 1. Problema Original
La clase original `ProcesadorPedidos` contenía una lógica altamente acoplada y anidada utilizando múltiples bloques `if-else` (hasta 6 niveles de profundidad) para determinar descuentos basados en el tipo de cliente comercial, monto y código promocional. Esto resultaba en código difícil de leer, mantener o escalar al añadir nuevos tipos de cliente o reglas de descuento.

### 2. Patrones Aplicados y Diagrama de Clases

#### Patrón Strategy
Se extrajeron los algoritmos de cálculo de descuentos hacia la interfaz `EstrategiaDescuento`. Se crearon implementaciones concretas de la interfaz:
- `DescuentoVIP`
- `DescuentoPremium`
- `DescuentoEstandar`

Esto eliminó completamente el anidamiento (de 6 a 0 niveles) al delegar el cálculo específico a la estrategia correspondiente del cliente.

#### Patrón Command
Se abstrajo la petición de calcular el descuento del pedido encapsulándola en un objeto mediante la interfaz `ComandoPedido`. Se implementó a través de `ComandoProcesarPedido` que inyecta tanto el modelo `Pedido` como su correspondiente `EstrategiaDescuento`. 

#### SelectorEstrategia
Funciona como un registro o factory liviano a través de un `Map<String, EstrategiaDescuento>` vinculando los tipos de cliente concretos en el constructor con la instancia de estrategia asignada, simplificando la selección a través de un simple *get* en lugar de un bloque *switch* o *if-else*.

### 3. Evidencias

Se capturaron la salida de la consola antes y después de la refactorización. La funcionalidad se conserva intacta con una arquitectura altamente cohesiva y no acoplada.

- **Salida Antes:** [salida_antes.txt](./docs/salida_antes.txt)
- **Captura Antes:** ![Captura Antes](./docs/captura_antes.png)
- **Salida Después:** [salida_despues.txt](./docs/salida_despues.txt)
- **Captura Después:** ![Captura Despues](./docs/captura_despues.png)