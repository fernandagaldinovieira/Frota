package com.example.frota.marca;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface MarcaRepository extends JpaRepository<Marca, Long>{
	 
}

