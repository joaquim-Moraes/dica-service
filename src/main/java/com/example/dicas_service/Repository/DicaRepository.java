package com.example.dicas_service.Repository;

import com.example.dicas_service.Entity.Dicas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DicaRepository extends JpaRepository<Dicas,Long> {
    Optional<Dicas> findById(Long id_dica);
    Optional<Dicas> findByTexto(String texto);

}
