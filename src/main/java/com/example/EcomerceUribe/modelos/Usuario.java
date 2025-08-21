package com.example.EcomerceUribe.modelos;

import ayudas.EstadosUsuarios;
import ayudas.TipoDocumento;

import java.time.LocalDate;

public class Usuario {
   //Integer id
    private Integer id;
   //String nombres
    private String nombre;
   //String correo
    private String correo;
   //String contraseña
    private String contraseña;
   //ENUM ESTADO(activo/inactivo)
    private EstadosUsuarios estado;
   //Localdate fechaNacimiento
    private LocalDate fechaNacimiento;
   //ENUM (Tipo Documento)(cc, extranjeria)
    private TipoDocumento tipoDocumento;
   //String documento
   private String documento;








}
