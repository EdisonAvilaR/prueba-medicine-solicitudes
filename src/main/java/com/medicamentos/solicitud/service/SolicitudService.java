/**
 * 
 */
package com.medicamentos.solicitud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.medicamentos.solicitud.entity.Medicamento;
import com.medicamentos.solicitud.entity.Solicitud;
import com.medicamentos.solicitud.repository.MedicamentosRepository;
import com.medicamentos.solicitud.repository.SolicitudRepository;

/**
 * 
 */
@Service
public class SolicitudService{
	
	//Inyeccion mediante constructor
	private final MedicamentosRepository medicineRepo;
	private final SolicitudRepository solicitudRepo;
	
	public SolicitudService(MedicamentosRepository medicineRepo, SolicitudRepository solicitudRepo) {
		this.medicineRepo = medicineRepo;
		this.solicitudRepo = solicitudRepo;
	}
	
	
	/**
	 * 
	 * @return
	 */
	public List<Medicamento> solicitudServ() {
		return medicineRepo.findAll();
	}
	
	/**
	 * 
	 * Guarda solicitudes
	 */
	public Solicitud saveSolicitudServ(Solicitud solicituds) {
		return solicitudRepo.save(solicituds);
	}
	
	/**
	 * 
	 *  busca todas las solicitudes
	 */
	public List<Solicitud> obtSolicitudServ() {
		return solicitudRepo.findAll();
	}
}
