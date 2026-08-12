package com.example.calma_back.models;

import java.time.LocalDate;
import java.util.UUID;

public class Pregunta {

    private UUID id;
   private String texto_pregunta;
   private String tipo_respuesta;
   private String categoria;
   private LocalDate orden;
   public UUID getId() {
    return id;
   }
   public void setId(UUID id) {
    this.id = id;
   }
   public String getTexto_pregunta() {
    return texto_pregunta;
   }
   public void setTexto_pregunta(String texto_pregunta) {
    this.texto_pregunta = texto_pregunta;
   }
   public String getTipo_respuesta() {
    return tipo_respuesta;
   }
   public void setTipo_respuesta(String tipo_respuesta) {
    this.tipo_respuesta = tipo_respuesta;
   }
   public String getCategoria() {
    return categoria;
   }
   public void setCategoria(String categoria) {
    this.categoria = categoria;
   }
   public LocalDate getOrden() {
    return orden;
   }
   public void setOrden(LocalDate orden) {
    this.orden = orden;
   }

   




}
