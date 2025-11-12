package cielo.com.cielo.application.contrato;

import cielo.com.cielo.infra.api.pedido.controller.post.request.PedidoRequestDTO;
import cielo.com.cielo.infra.api.pedido.controller.post.response.PedidoResponseDTO;

public interface PedidoContratoCielo {

    PedidoResponseDTO gerarPedido(PedidoRequestDTO pedidoRequestDTO);

    PedidoResponseDTO buscarPedido(Long id);

}
