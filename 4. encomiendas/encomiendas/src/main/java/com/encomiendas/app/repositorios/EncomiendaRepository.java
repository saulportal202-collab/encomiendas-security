package com.encomiendas.app.repositorios;

import com.encomiendas.app.entidades.Encomienda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EncomiendaRepository extends JpaRepository<Encomienda, Long> {
}
