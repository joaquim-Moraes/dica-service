package com.example.dicas_service.Controller;


import com.example.dicas_service.Entity.Dicas;
import com.example.dicas_service.Repository.DicaRepository;
import com.example.dicas_service.Service.DicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("dica")
public class DicaController {

    @Autowired
    private final DicaService dicaService;

    public DicaController(DicaService dicaService) {
        this.dicaService = dicaService;
    }

    @PostMapping("criar")
    public Dicas cadastrarDica(@RequestBody Dicas dica){
        return dicaService.cadastrarDica(dica);
    }
    @GetMapping("ListarDicas")
    public List<Dicas> listarDica(){
        return dicaService.ListarDicas();
    }
    @GetMapping("{id}")
    public Optional<Dicas> buscarDicaPorId(@PathVariable Long id){
        return dicaService.acharPorID(id);
    }
    @PutMapping("{id}")
    public Dicas atualizarDica(@PathVariable Long id, @RequestBody Dicas dica, String texto){
        // No Controller (Corrigido)
        Dicas dicaExistente = dicaService.acharPorID(id)
                .orElseThrow(() -> new RuntimeException("Dica não encontrada com id: " + id));
        Dicas dicaAtualizada = dicaService.atualizarDica(
                dicaExistente,
                dica.getTexto()
        );

        return dicaAtualizada;
    }
    @DeleteMapping("{id}")
    public String deletarDica(@PathVariable Long id){
        dicaService.deletarDicaById(id);
        return "Dica deletada";
    }

}
