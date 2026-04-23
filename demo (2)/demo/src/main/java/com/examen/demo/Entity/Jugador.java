package com.examen.demo.Entity;

import jakarta.persistence.*;

@Entity
public class Jugador {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long Id;
    private String nombre;
    private double saldo;
    private boolean activo;

    public Long getId(){
        return Id;
    }

    public void setId(Long id) {
        this.Id = Id;
    }

    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre = nombre;}

    public double getSaldo(){ return saldo;}
    public void setSaldo(double saldo){this.saldo = saldo;}

    public boolean isActivo(){return activo;}
    public void setActivo(boolean activo){this.saldo = saldo;}

}
