package com.example.Cliente.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;

@Entity
public class Cliente {
    @Id
    private Long cedula;
    @Column (name = "nombre", nullable = false)
    private String nombre;
    @Column (name = "email", nullable = false)
    private String email;
    @Column (name = "celular", nullable = false)
    private String celular;

    //Contructor
    public Cliente() {
    }
    public Cliente(Long cedula, String nombre, String email, String celular) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.email = email;
        this.celular = celular;
    }
    //Getters y Setters
    public Long getCedula() {
        return cedula;
    }
    public void setCedula(Long cedula) {
        this.cedula = cedula;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCelular() {
        return celular;
    }
    public void setCelular(String celular) {
        this.celular = celular;
    }

}

