package cielo.com.cielo.application.service;

import cielo.com.cielo.application.contrato.PedidoContratoCielo;
import cielo.com.cielo.infra.api.pedido.controller.post.request.PedidoRequestDTO;
import cielo.com.cielo.infra.api.pedido.controller.post.response.PedidoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoServiceCielo implements PedidoContratoCielo {

    //TODO
    //private final PedidoGatewayCielo gatewayCielo;


    @Override
    public PedidoResponseDTO gerarPedido(PedidoRequestDTO pedidoRequestDTO) {
        //POST /orders
        //o Recebe um JSON com id, items (lista com sku, quantity, price).
        //o Calcula o total e retorna o pedido criado.

        // TODO 1 validar numero do pedido pelo id

        // TODO 2 criar lista otimizar para cancular e somar o valor total do produtos (quantidade e preco)

        return null;
    }

    @Override
    public PedidoResponseDTO buscarPedido(Long id) {
        return null;
    }
}
