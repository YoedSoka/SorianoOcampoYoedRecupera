package com.examen.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tiro")
public class Tiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne
    @JoinColumn(name = "Id_partida")
    private Partida partida;
    private double valorDado1;
    private double valorDado2;
    private double suma;
    private boolean esGanador;

    public Long getId(){
        return Id;
    }

    public void setId(Long id) {
        this.Id = Id;
    }

    public double getValorDado1(){ return valorDado1;}
    public void setValorDado1(double saldo){this.valorDado1 = saldo;}

    public double getValorDado2(){ return valorDado2;}
    public void setValorDado2(double saldo){this.valorDado2 = saldo;}

    public double getSuma(){ return suma;}
    public void setSuma(double saldo){this.suma = saldo;}

    public boolean isEsGanador(){return esGanador;}
    public void setEsGanador(boolean activo){this.esGanador = esGanador;}

}
