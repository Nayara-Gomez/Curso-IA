package com.tuempresa.insurecar.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import lombok.*;
import java.util.*;

@Entity
@Getter @Setter
public class Poliza {

    @Id
    @GeneratedValue(generator="system-uuid")
    @GenericGenerator(name="system-uuid", strategy="uuid")
    String numero;

    @Column(length=15)
    @ManyToOne
    //@ReferenceView("simple")
    Cliente cliente;

    @ManyToOne
    //@ReferenceView("simple")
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
