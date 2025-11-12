package cielo.com.cielo.infra.api.pedido.controller.post.response;

import cielo.com.cielo.infra.api.pedido.controller.post.request.ItemsRequestPedidoDTO;

public record PedidoResponseDTO(
        Integer id,
        ItemsRequestPedidoDTO items
) {
}
