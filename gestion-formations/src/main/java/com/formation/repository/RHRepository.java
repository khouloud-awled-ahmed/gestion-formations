package com.formation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.formation.model.RH;

@Repository
public interface RHRepository extends JpaRepository<RH, Long> {
    Optional<RH> findByEmail(String email);
}