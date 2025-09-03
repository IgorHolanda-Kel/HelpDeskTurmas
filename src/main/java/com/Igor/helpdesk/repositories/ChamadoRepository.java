package com.Igor.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Igor.helpdesk.domain.Chamado;

public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {

}
