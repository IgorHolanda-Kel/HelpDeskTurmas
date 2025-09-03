package com.Igor.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Igor.helpdesk.domain.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {

}
