package com.portfolio.tasktracker.repository;

import com.portfolio.tasktracker.model.Desenvolvedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DesenvolvedorRepository extends JpaRepository<Desenvolvedor, Long> {
    Optional<Desenvolvedor> findByEmail(String email);
}
