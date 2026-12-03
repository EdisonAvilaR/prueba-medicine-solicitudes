/**
 * 
 */
package com.medicamentos.solicitud.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medicamentos.solicitud.entity.Medicamento;
import com.medicamentos.solicitud.entity.Solicitud;
import com.medicamentos.solicitud.service.SolicitudService;


/**
 * Controlador de Solicitudes 
 */

@RestController
@RequestMapping("/solicitud")
@CrossOrigin(origins = "*")
public class SolicitudController {
	
	private final SolicitudService solicitudServ;
	
	public SolicitudController(SolicitudService solicitudServ) {
		this.solicitudServ = solicitudServ;
		
	}
	
	@GetMapping("/all")
	public List<Medicamento> obtSolicitudAll(){
		
		List<Medicamento> obtSolicituds =  solicitudServ.solicitudServ();
		if(obtSolicituds == null || obtSolicituds.isEmpty()) {
			return Collections.emptyList();
		}
		return obtSolicituds;
	}
	
	@PostMapping("saved")
	public Solicitud saveSolicitud(@RequestBody Solicitud solicitud) {
		return solicitudServ.saveSolicitudServ(solicitud);
	}
	
	@GetMapping("/obtSolicitud")
	public List<Solicitud> solicitudObtEntity(){
		
		List<Solicitud> solicituds = solicitudServ.obtSolicitudServ();
		if(solicituds == null) {
			return Collections.emptyList();
		}
		return solicituds;
	}	
}
