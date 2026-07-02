package com.tuempresa.insurecar.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import lombok.*;
import java.util.*;

@Entity
@Getter @Setter
@View(members="numero; cliente; vehiculo; fechaInicio; fechaFin; primaTotal; estado; coberturas")
public class Poliza {

    @Id
    @Column(length=20)
    String numero;

    @ManyToOne
    @Required
    @ReferenceView("simple")
    Cliente cliente;

    @ManyToOne
    @Required
    @ReferenceView("simple")
    Vehiculo vehiculo;

    @Required
    java.util.Date fechaInicio;

    java.util.Date fechaFin;

    @Money
    java.math.BigDecimal primaTotal;

    @Column(length=20)
    String estado;

    @ElementCollection
    @ListProperties("tipo, sumaAsegurada, prima")
    Collection<Cobertura> coberturas;
}
