package com.eafit.taller01.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "taller_arbitros")
public class Arbitro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // primitivo (wrapper), autogenerado

    @NotBlank
    @Size(max = 50)
    private String escalafon; // p.ej., "PROFESIONAL", "REGIONAL"

    @NotBlank
    @Size(max = 50)
    private String especialidad; // p.ej., "PRINCIPAL", "ASISTENTE"

    @NotBlank
    @Size(max = 255)
    private String urlFoto; // URL en texto

    // YYYY-MM-DD (validamos formato de texto)
    @NotBlank
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "Formato esperado: YYYY-MM-DD")
    private String disponibilidadFecha;

    public Arbitro() {}

    // Getters/Setters
    public Long getId() { return id; }

    public String getEscalafon() { return escalafon; }
    public void setEscalafon(String escalafon) { this.escalafon = escalafon; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getUrlFoto() { return urlFoto; }
    public void setUrlFoto(String urlFoto) { this.urlFoto = urlFoto; }

    public String getDisponibilidadFecha() { return disponibilidadFecha; }
    public void setDisponibilidadFecha(String disponibilidadFecha) { this.disponibilidadFecha = disponibilidadFecha; }
}
