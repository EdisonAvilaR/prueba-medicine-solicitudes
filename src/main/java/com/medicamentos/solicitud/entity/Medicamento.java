/**
 * 
 */
package com.medicamentos.solicitud.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entida de usuarios
 */
@Entity
@Table(name = "MEDICINE")
public class Medicamento {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NAME_MEDICINE", nullable = false)
    private String nombreMedicamento;

    @Column(name = "TYPE", nullable = false)
    private Boolean tipoPos;

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @return the nombreMedicamento
	 */
	public String getNombreMedicamento() {
		return nombreMedicamento;
	}

	/**
	 * @return the tipoPos
	 */
	public Boolean getTipoPos() {
		return tipoPos;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @param nombreMedicamento the nombreMedicamento to set
	 */
	public void setNombreMedicamento(String nombreMedicamento) {
		this.nombreMedicamento = nombreMedicamento;
	}

	/**
	 * @param tipoPos the tipoPos to set
	 */
	public void setTipoPos(Boolean tipoPos) {
		this.tipoPos = tipoPos;
	}

}
