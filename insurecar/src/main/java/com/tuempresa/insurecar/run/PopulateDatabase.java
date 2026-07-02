package com.tuempresa.insurecar.run;

import com.tuempresa.insurecar.modelo.*;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.*;

public class PopulateDatabase {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("standalone");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            System.out.println("Transaction started.");

            // Crear clientes
            Cliente cliente1 = new Cliente();
            cliente1.setDni("12345678A");
            cliente1.setNombre("Juan");
            cliente1.setApellidos("Garcia");
            cliente1.setTelefono("612345678");
            cliente1.setEmail("juan.garcia@email.com");
            cliente1.setDireccion("Calle Mayor 1, Madrid");
            em.persist(cliente1);
            System.out.println("Cliente 1 persisted.");

            Cliente cliente2 = new Cliente();
            cliente2.setDni("87654321B");
            cliente2.setNombre("Maria");
            cliente2.setApellidos("Lopez");
            cliente2.setTelefono("623456789");
            cliente2.setEmail("maria.lopez@email.com");
            cliente2.setDireccion("Avenida Libertad 45, Barcelona");
            em.persist(cliente2);
            System.out.println("Cliente 2 persisted.");

            Cliente cliente3 = new Cliente();
            cliente3.setDni("11223344C");
            cliente3.setNombre("Carlos");
            cliente3.setApellidos("Martinez");
            cliente3.setTelefono("634567890");
            cliente3.setEmail("carlos.martinez@email.com");
            cliente3.setDireccion("Plaza España 12, Valencia");
            em.persist(cliente3);
            System.out.println("Cliente 3 persisted.");

            // Crear vehículos
            Vehiculo vehiculo1 = new Vehiculo();
            vehiculo1.setMatricula("1234ABC");
            vehiculo1.setMarca("Toyota");
            vehiculo1.setModelo("Corolla");
            vehiculo1.setAnio(2020);
            vehiculo1.setColor("Rojo");
            em.persist(vehiculo1);
            System.out.println("Vehiculo 1 persisted.");

            Vehiculo vehiculo2 = new Vehiculo();
            vehiculo2.setMatricula("5678DEF");
            vehiculo2.setMarca("Renault");
            vehiculo2.setModelo("Clio");
            vehiculo2.setAnio(2021);
            vehiculo2.setColor("Azul");
            em.persist(vehiculo2);
            System.out.println("Vehiculo 2 persisted.");

            Vehiculo vehiculo3 = new Vehiculo();
            vehiculo3.setMatricula("9012GHI");
            vehiculo3.setMarca("Seat");
            vehiculo3.setModelo("Ibiza");
            vehiculo3.setAnio(2019);
            vehiculo3.setColor("Blanco");
            em.persist(vehiculo3);
            System.out.println("Vehiculo 3 persisted.");

            // Crear pólizas con coberturas
            Poliza poliza1 = new Poliza();
            poliza1.setNumero("POL-001");
            poliza1.setCliente(cliente1);
            poliza1.setVehiculo(vehiculo1);
            poliza1.setFechaInicio(new GregorianCalendar(2024, 0, 1).getTime());
            poliza1.setFechaFin(new GregorianCalendar(2024, 11, 31).getTime());
            poliza1.setPrimaTotal(new BigDecimal("450.00"));
            poliza1.setEstado("ACTIVA");

            Set<Cobertura> coberturas1 = new HashSet<>();
            Cobertura c1 = new Cobertura();
            c1.setTipo("Responsabilidad Civil");
            c1.setSumaAsegurada(new BigDecimal("50000.00"));
            c1.setPrima(new BigDecimal("150.00"));
            coberturas1.add(c1);

            Cobertura c2 = new Cobertura();
            c2.setTipo("Robo");
            c2.setSumaAsegurada(new BigDecimal("15000.00"));
            c2.setPrima(new BigDecimal("200.00"));
            coberturas1.add(c2);

            Cobertura c3 = new Cobertura();
            c3.setTipo("Daños Propios");
            c3.setSumaAsegurada(new BigDecimal("10000.00"));
            c3.setPrima(new BigDecimal("100.00"));
            coberturas1.add(c3);

            poliza1.setCoberturas(coberturas1);
            em.persist(poliza1);
            System.out.println("Poliza 1 persisted.");

            Poliza poliza2 = new Poliza();
            poliza2.setNumero("POL-002");
            poliza2.setCliente(cliente2);
            poliza2.setVehiculo(vehiculo2);
            poliza2.setFechaInicio(new GregorianCalendar(2024, 2, 15).getTime());
            poliza2.setFechaFin(new GregorianCalendar(2025, 2, 14).getTime());
            poliza2.setPrimaTotal(new BigDecimal("520.00"));
            poliza2.setEstado("ACTIVA");

            Set<Cobertura> coberturas2 = new HashSet<>();
            Cobertura c4 = new Cobertura();
            c4.setTipo("Responsabilidad Civil");
            c4.setSumaAsegurada(new BigDecimal("60000.00"));
            c4.setPrima(new BigDecimal("180.00"));
            coberturas2.add(c4);

            Cobertura c5 = new Cobertura();
            c5.setTipo("Robo");
            c5.setSumaAsegurada(new BigDecimal("20000.00"));
            c5.setPrima(new BigDecimal("250.00"));
            coberturas2.add(c5);

            Cobertura c6 = new Cobertura();
            c6.setTipo("Daños Propios");
            c6.setSumaAsegurada(new BigDecimal("12000.00"));
            c6.setPrima(new BigDecimal("90.00"));
            coberturas2.add(c6);

            poliza2.setCoberturas(coberturas2);
            em.persist(poliza2);
            System.out.println("Poliza 2 persisted.");

            Poliza poliza3 = new Poliza();
            poliza3.setNumero("POL-003");
            poliza3.setCliente(cliente3);
            poliza3.setVehiculo(vehiculo3);
            poliza3.setFechaInicio(new GregorianCalendar(2024, 5, 1).getTime());
            poliza3.setFechaFin(new GregorianCalendar(2025, 4, 31).getTime());
            poliza3.setPrimaTotal(new BigDecimal("380.00"));
            poliza3.setEstado("PENDIENTE");

            Set<Cobertura> coberturas3 = new HashSet<>();
            Cobertura c7 = new Cobertura();
            c7.setTipo("Responsabilidad Civil");
            c7.setSumaAsegurada(new BigDecimal("40000.00"));
            c7.setPrima(new BigDecimal("120.00"));
            coberturas3.add(c7);

            Cobertura c8 = new Cobertura();
            c8.setTipo("Robo");
            c8.setSumaAsegurada(new BigDecimal("10000.00"));
            c8.setPrima(new BigDecimal("150.00"));
            coberturas3.add(c8);

            Cobertura c9 = new Cobertura();
            c9.setTipo("Daños Propios");
            c9.setSumaAsegurada(new BigDecimal("8000.00"));
            c9.setPrima(new BigDecimal("110.00"));
            coberturas3.add(c9);

            poliza3.setCoberturas(coberturas3);
            em.persist(poliza3);
            System.out.println("Poliza 3 persisted.");

            em.flush();
            em.getTransaction().commit();
            System.out.println("Sample data inserted successfully.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
