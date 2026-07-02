package com.tuempresa.insurecar.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;

@Entity
@Getter @Setter
@Views({
    @View(members="dni, nombre, apellidos"),
    @View(name="simple", members="dni, nombre")
})
public class Cliente {

    @Id
    @Column(length=15)
    String dni;

    @Column(length=50)
    @Required
    String nombre;

    @Column(length=50)
    String apellidos;

    @Column(length=20)
    String telefono;

    @Column(length=100)
    String email;

    @Column(length=200)
    String direccion;
}
