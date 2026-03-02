package com.gmg.barberflow.controller;

import com.gmg.barberflow.entity.Servico;
import com.gmg.barberflow.service.ServicoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
public class ServicoController {
    private final ServicoService servicoService;

    public ServicoController(ServicoService servicoService) {
        this.servicoService = servicoService;
    }

    @PostMapping
    List<Servico> createServico(@RequestBody @Valid Servico servico){
        return servicoService.createServico(servico);
    }

    @GetMapping
    List<Servico> getAllServico(){
        return servicoService.getAllServico();
    }

    @GetMapping("{id}")
    List<Servico> getByIdServico(@PathVariable Long id){
        return servicoService.getByIdServico(id);
    }

    @PutMapping("{id}")
    Servico updateServico(@PathVariable Long id,
                          @RequestBody Servico servico){
        return servicoService.updateServico(id, servico);
    }

    @DeleteMapping("{id}")
    List<Servico> deleteServico(@PathVariable Long id){
        return servicoService.deleteServico(id);
    }
}
