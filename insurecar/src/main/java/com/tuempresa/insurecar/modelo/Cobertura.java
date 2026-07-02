package com.tuempresa.insurecar.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import lombok.*;

@Embeddable
@Getter @Setter
public class Cobertura {

    @Column(length=50)
    @Required
    String tipo;

    @Money
    java.math.BigDecimal sumaAsegurada;

    @Money
    java.math.BigDecimal prima;
}
