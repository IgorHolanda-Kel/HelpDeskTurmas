package com.Igor.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Igor.helpdesk.domain.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer>{

}
