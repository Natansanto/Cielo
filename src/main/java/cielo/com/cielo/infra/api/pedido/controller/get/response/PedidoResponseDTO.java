package cielo.com.cielo.infra.api.pedido.controller.get.response;

import cielo.com.cielo.infra.api.pedido.controller.post.request.ItemsRequestPedidoDTO;

public record PedidoResponseDTO(
        Integer id,
        ItemsRequestPedidoDTO items
) {
}
