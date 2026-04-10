package com.prova.receita.service;

import com.prova.receita.model.Receita;
import com.prova.receita.model.Ingrediente;
import com.prova.receita.repository.ReceitaRepository;
import com.prova.receita.repository.IngredienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceitaService {

    @Autowired
    private ReceitaRepository receitaRepository;

    @Autowired
    private IngredienteRepository ingredienteRepository;

    public List<Receita> findAll() {
        return receitaRepository.findAll();
    }

    public Receita findById(Long id) {
        return receitaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("A receita de ID: " + id + " não foi encontrada"));
    }

    public Receita save(Receita receita) {
        return receitaRepository.save(receita);
    }

    public Receita update(Long id, Receita receita) {
        Receita receitaExistente = receitaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("A receita com o ID: " + id + " não foi encontrada."));

        receitaExistente.setNome(receita.getNome());
        receitaExistente.setTempoPreparo(receita.getTempoPreparo());
        receitaExistente.setCustoAproximado(receita.getCustoAproximado());

        return receitaRepository.save(receitaExistente);
    }

    public void delete(Long id) {
        Receita receita = findById(id);
        receitaRepository.delete(receita);
    }

    public Receita addIngrediente(Long receitaId, Long ingredienteId) {
        Receita receita = findById(receitaId);

        Ingrediente ingrediente = ingredienteRepository.findById(ingredienteId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Ingrediente não encontrado com ID: " + ingredienteId));

        receita.addIngrediente(ingrediente);
        return receitaRepository.save(receita);
    }

    public Receita removeIngrediente(Long receitaId, Long ingredienteId) {
        Receita receita = findById(receitaId);

        Ingrediente ingrediente = ingredienteRepository.findById(ingredienteId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Ingrediente não encontrado com ID: " + ingredienteId));

        receita.removeIngrediente(ingrediente);
        return receitaRepository.save(receita);
    }
}