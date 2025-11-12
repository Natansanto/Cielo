package cielo.com.cielo.infra.api.pedido.controller.post.request;

public record ItemsRequestPedidoDTO(
        String sku,
        String quantity,
        String price
) {
}
