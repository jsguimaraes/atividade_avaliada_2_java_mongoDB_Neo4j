package topicobd.trabalho2eventos.controller;

import topicobd.trabalho2eventos.domain.CidadeNode;
import topicobd.trabalho2eventos.service.LogisticaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logistica")
public class LogisticaController {

    private final LogisticaService service;

    public LogisticaController(LogisticaService service) {
        this.service = service;
    }

    @PostMapping("/rotas")
    public String criarRota(@RequestParam String origem, @RequestParam String destino) {
        service.criarRota(origem, destino);
        return "Rota criada: " + origem + " -> " + destino;
    }

    @GetMapping("/alcancaveis")
    public List<CidadeNode> buscarAlcancaveis(@RequestParam String origem) {
        return service.buscarAlcancaveis(origem);
    }
}