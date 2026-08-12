package com.example.calma_back.models;

import java.time.LocalDate;
import java.util.UUID;

public class Evaluacion {

    private UUID id;
   private String id_Evaluacion;
   private String id_usuario;
   private LocalDate fecha_evaluacion;
   private Integer puntaje_total;
   private String nivel_riesgo;
   public UUID getId() {
    return id;
   }
   public void setId(UUID id) {
    this.id = id;
   }
   public String getId_Evaluacion() {
    return id_Evaluacion;
   }
   public void setId_Evaluacion(String id_Evaluacion) {
    this.id_Evaluacion = id_Evaluacion;
   }
   public String getId_usuario() {
    return id_usuario;
   }
   public void setId_usuario(String id_usuario) {
    this.id_usuario = id_usuario;
   }
   public LocalDate getFecha_evaluacion() {
    return fecha_evaluacion;
   }
   public void setFecha_evaluacion(LocalDate fecha_evaluacion) {
    this.fecha_evaluacion = fecha_evaluacion;
   }
   public Integer getPuntaje_total() {
    return puntaje_total;
   }
   public void setPuntaje_total(Integer puntaje_total) {
    this.puntaje_total = puntaje_total;
   }
   public String getNivel_riesgo() {
    return nivel_riesgo;
   }
   public void setNivel_riesgo(String nivel_riesgo) {
    this.nivel_riesgo = nivel_riesgo;
   }

   


    

}
