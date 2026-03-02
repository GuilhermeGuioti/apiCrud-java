package com.gmg.barberflow.service;

import com.gmg.barberflow.entity.Servico;
import com.gmg.barberflow.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {
    private ServicoRepository servicoRepository;

    public ServicoService(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    public List<Servico> createServico(Servico servico){
        servicoRepository.save(servico);
        return getAllServico();
    }

    public List<Servico> getAllServico(){
        return servicoRepository.findAll();
    }

    public List<Servico> getByIdServico(Long id){
        Servico servico = servicoRepository.findById(id).orElse(null);
        return List.of(servico);
    }

    public Servico updateServico(Long id, Servico servico){

        Servico servicoExistente = servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));

        servicoExistente.setNome_servico(servico.getNome_servico());
        servicoExistente.setPreco(servico.getPreco());
        servicoExistente.setDuracao(servico.getDuracao());

        return servicoRepository.save(servicoExistente);
    }

    public List<Servico> deleteServico(Long id){
        servicoRepository.deleteById(id);
        return getAllServico();
    }
}
