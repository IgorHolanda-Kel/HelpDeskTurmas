package com.Igor.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Igor.helpdesk.domain.Tecnico;

public interface TecnicoRepository extends JpaRepository<Tecnico, Integer> {

}
