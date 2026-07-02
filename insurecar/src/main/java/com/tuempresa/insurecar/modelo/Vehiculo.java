package com.tuempresa.insurecar.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;

@Entity
@Getter @Setter
@Views({
    @View(members="matricula; marca; modelo; anio; color"),
    @View(name="simple", members="matricula; marca")
})
public class Vehiculo {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;

    @Column(length=20)
    @Required
    String matricula;

    @Column(length=30)
    @Required
    String marca;

    @Column(length=30)
    String modelo;

    int anio;

    @Column(length=20)
    String color;
}
