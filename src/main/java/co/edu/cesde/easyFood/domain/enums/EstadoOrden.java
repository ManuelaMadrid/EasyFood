package co.edu.cesde.easyFood.domain.enums;

// Enum EstadoOrden: define los estados posibles de un pedido
// En cualquier momento puede pasar a CANCELADO
public enum EstadoOrden {

    PENDIENTE,      // El usuario acaba de hacer el pedido
    CONFIRMADO,     // El restaurante aceptó el pedido
    PREPARANDO,     // El restaurante está preparando la comida
    ENVIANDO,       // El pedido va en camino
    ENTREGADO,      // El cliente recibió su pedido
    CANCELADO       // El pedido fue cancelado
}