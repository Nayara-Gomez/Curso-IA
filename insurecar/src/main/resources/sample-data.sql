-- Sample data for Cliente
INSERT INTO Cliente (dni, nombre, apellidos, telefono, email, direccion) VALUES ('12345678A', 'Juan', 'Garcia', '612345678', 'juan.garcia@email.com', 'Calle Mayor 1, Madrid');
INSERT INTO Cliente (dni, nombre, apellidos, telefono, email, direccion) VALUES ('87654321B', 'Maria', 'Lopez', '623456789', 'maria.lopez@email.com', 'Avenida Libertad 45, Barcelona');
INSERT INTO Cliente (dni, nombre, apellidos, telefono, email, direccion) VALUES ('11223344C', 'Carlos', 'Martinez', '634567890', 'carlos.martinez@email.com', 'Plaza España 12, Valencia');

-- Sample data for Vehiculo
INSERT INTO Vehiculo (id, matricula, marca, modelo, anio, color) VALUES (1, '1234ABC', 'Toyota', 'Corolla', 2020, 'Rojo');
INSERT INTO Vehiculo (id, matricula, marca, modelo, anio, color) VALUES (2, '5678DEF', 'Renault', 'Clio', 2021, 'Azul');
INSERT INTO Vehiculo (id, matricula, marca, modelo, anio, color) VALUES (3, '9012GHI', 'Seat', 'Ibiza', 2019, 'Blanco');

-- Sample data for Poliza
INSERT INTO Poliza (numero, cliente_dni, vehiculo_id, fechaInicio, fechaFin, primaTotal, estado) VALUES ('POL-001', '12345678A', 1, '2024-01-01', '2024-12-31', 450.00, 'ACTIVA');
INSERT INTO Poliza (numero, cliente_dni, vehiculo_id, fechaInicio, fechaFin, primaTotal, estado) VALUES ('POL-002', '87654321B', 2, '2024-03-15', '2025-03-14', 520.00, 'ACTIVA');
INSERT INTO Poliza (numero, cliente_dni, vehiculo_id, fechaInicio, fechaFin, primaTotal, estado) VALUES ('POL-003', '11223344C', 3, '2024-06-01', '2025-05-31', 380.00, 'PENDIENTE');

-- Sample data for Cobertura (Poliza_coberturas)
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-001', 'Responsabilidad Civil', 50000.00, 150.00);
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-001', 'Robo', 15000.00, 200.00);
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-001', 'Daños Propios', 10000.00, 100.00);

INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-002', 'Responsabilidad Civil', 60000.00, 180.00);
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-002', 'Robo', 20000.00, 250.00);
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-002', 'Daños Propios', 12000.00, 90.00);

INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-003', 'Responsabilidad Civil', 40000.00, 120.00);
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-003', 'Robo', 10000.00, 150.00);
INSERT INTO Poliza_coberturas (Poliza_numero, tipo, sumaAsegurada, prima) VALUES ('POL-003', 'Daños Propios', 8000.00, 110.00);
