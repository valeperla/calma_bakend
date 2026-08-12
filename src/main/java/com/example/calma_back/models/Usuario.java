package com.example.calma_back.models;

import java.util.UUID;

public class Usuario {
   private UUID id;
   private String nombre_usuario;
   private String correo;
   private String contrasena_hash;
   public UUID getId() {
    return id;
   }
   public void setId(UUID id) {
    this.id = id;
   }
   public String getNombre_usuario() {
    return nombre_usuario;
   }
   public void setNombre_usuario(String nombre_usuario) {
    this.nombre_usuario = nombre_usuario;
   }
   public String getCorreo() {
    return correo;
   }
   public void setCorreo(String correo) {
    this.correo = correo;
   }
   public String getContrasena_hash() {
    return contrasena_hash;
   }
   public void setContrasena_hash(String contrasena_hash) {
    this.contrasena_hash = contrasena_hash;
   }



}
