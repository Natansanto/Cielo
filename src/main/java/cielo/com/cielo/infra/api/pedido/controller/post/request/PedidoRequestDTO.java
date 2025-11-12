package cielo.com.cielo.infra.api.pedido.controller.post.request;

public record PedidoRequestDTO(
        Integer id,
        ItemsRequestPedidoDTO items
) {
}
