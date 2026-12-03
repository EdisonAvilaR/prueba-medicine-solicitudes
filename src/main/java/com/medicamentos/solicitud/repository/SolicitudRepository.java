/**
 * 
 */
package com.medicamentos.solicitud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.medicamentos.solicitud.entity.Medicamento;
import com.medicamentos.solicitud.entity.Solicitud;

/**
 * Implementa repositorio para Solicitudes
 */
@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Long>{

}
