package com.tuempresa.insurecar.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;

@Entity
@Getter @Setter
public class Vehiculo {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;

    @Column(length=20)
    @Required
    String matricula;

    @Column(length=50)
    @Required
    String marca;

    @Column(length=50)
    String modelo;

    int anio;

    @Column(length=20)
    String color;
}
