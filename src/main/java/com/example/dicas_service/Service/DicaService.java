package com.example.dicas_service.Service;


import com.example.dicas_service.Entity.Dicas;
import com.example.dicas_service.Repository.DicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DicaService {

    @Autowired
    private final DicaRepository dicaRepository;


    public DicaService(DicaRepository dicaRepository) {
        this.dicaRepository = dicaRepository;
    }


    public Dicas cadastrarDica(Dicas dica) {
        String textoParaValidar = dica.getTexto();

        validarTexto(textoParaValidar);
        Dicas dicaSalva = dicaRepository.save(dica);
        return dicaSalva;
    }
    public Dicas atualizarDica(Dicas dica,String texto){
        dica.setTexto(texto);
        if (texto.isEmpty()){
            validarTexto(dica.getTexto());
        }
        Dicas dicaSalva = dicaRepository.save(dica);
        return dicaSalva;
    }

    public List<Dicas> ListarDicas() {
       return dicaRepository.findAll();
    }

    public Optional<Dicas> acharPorID(Long id) {
        return dicaRepository.findById(id);
    }
    public Optional<Dicas> acharPorTexto(String texto) {
        return dicaRepository.findByTexto(texto);
    }

    public void deletarDicaById(Long id) {
        dicaRepository.deleteById(id);
    }
    private void validarTexto(String texto){
        if(texto.isEmpty()){
            throw new IllegalArgumentException("O campo esta em branco");
        }
    }
}
