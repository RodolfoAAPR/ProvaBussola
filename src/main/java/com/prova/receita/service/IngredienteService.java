package com.prova.receita.service;

import com.prova.receita.model.Ingrediente;
import com.prova.receita.repository.IngredienteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngredienteService {

    @Autowired
    private IngredienteRepository ingredienteRepository;


    public List<Ingrediente> buscaTodosIngredientes(){
        return ingredienteRepository.findAll();
    }

    public Ingrediente buscaIngredientesPorId(Long id){
        return ingredienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("O ingrediente de ID: " + id + " não foi encontrado"));
    }

    public Ingrediente addIngrediente(Ingrediente ingrediente){
        return ingredienteRepository.save(ingrediente);
    }

    public Ingrediente atualizaIngrediente(Ingrediente ingrediente, Long id) {
        Ingrediente newIngrediente = ingredienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("O ingrediente com o ID: " + id + " não foi encontrada."));

        newIngrediente.setNome(ingrediente.getNome());

        return ingredienteRepository.save(newIngrediente);
    }

    public void removeIngrediente(Long id){
        ingredienteRepository.deleteById(id);
    }
}
