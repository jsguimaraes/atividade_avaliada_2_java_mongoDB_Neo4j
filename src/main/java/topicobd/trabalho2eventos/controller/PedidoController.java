package topicobd.trabalho2eventos.controller;

import topicobd.trabalho2eventos.domain.PedidoDoc;
import topicobd.trabalho2eventos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> criarPedido(@RequestBody PedidoDoc pedido) {
        try {
            PedidoDoc salvo = service.salvarPedido(pedido);
            return ResponseEntity.ok(salvo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}