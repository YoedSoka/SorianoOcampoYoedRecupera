package com.examen.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "partida)")
public class Partida {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long Id;
    private String fecha;
    private String estado;
    @ManyToOne
    @JoinColumn(name = "Id_tiro")
    private Tiro tiro;

    public double getId(){ return Id;}
    public void setId(double saldo){this.Id = saldo;}

    public double getFecha(){ return fecha;}
    public void setFecha(double saldo){this.fecha = saldo;}

    public double getEstado(){ return estado;}
    public void setEstado(double saldo){this.estado = saldo;}


}
