package cielo.com.cielo.infra.api.pedido.controller;

import cielo.com.cielo.application.contrato.PedidoContratoCielo;
import cielo.com.cielo.infra.api.pedido.PedidoCieloApi;
import cielo.com.cielo.infra.api.pedido.controller.post.request.PedidoRequestDTO;
import cielo.com.cielo.infra.api.pedido.controller.post.response.PedidoResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@AllArgsConstructor
@RestController("cielo/")
public class PedidoControllerCieloApi implements PedidoCieloApi {

    private final PedidoContratoCielo pedidoContratoCielo;

    @PostMapping("orders")
    public PedidoResponseDTO gerarPedido(PedidoRequestDTO pedidoRequestDTO) {
        // TODO
        var teste = pedidoContratoCielo.gerarPedido(pedidoRequestDTO);
        return null;
    }

    @GetMapping("orders/{id}")
    public PedidoResponseDTO buscarPedido(PedidoRequestDTO pedidoRequestDTO) {
        // TODO
        var teste = pedidoContratoCielo.gerarPedido(pedidoRequestDTO);
        return null;
    }

}
