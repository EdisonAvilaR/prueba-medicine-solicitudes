/**
 * 
 */
package com.medicamentos.solicitud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.medicamentos.solicitud.entity.Medicamento;

/**
 * Implementa repositorio para medicamentos
 */
@Repository
public interface MedicamentosRepository extends JpaRepository<Medicamento, Long>{

}
