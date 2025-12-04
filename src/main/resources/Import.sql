DELETE FROM observaciones;
DELETE FROM planetas;

INSERT INTO planetas (nombre, tipo) VALUES
('Marte', 'rocoso'),
('Júpiter', 'gaseoso'),
('Saturno', 'gaseoso'),
('Venus', 'rocoso'),
('Urano', 'gaseoso');

INSERT INTO observaciones (fecha, descripcion, planeta_id) VALUES
('2024-03-15', 'Observación detallada de la superficie marciana', 1),
('2024-04-20', 'Tormenta de polvo en el hemisferio norte', 1),
('2024-05-10', 'Capa de hielo polar visible', 1);


INSERT INTO observaciones (fecha, descripcion, planeta_id) VALUES
('2024-03-18', 'Cuatro lunas visibles', 2),
('2024-04-25', 'Gran Mancha Roja', 2);

-- Insertar observaciones de Saturno (id 3)
INSERT INTO observaciones (fecha, descripcion, planeta_id) VALUES
('2024-03-22', 'Anillos inclinados 25°', 3),
('2024-05-05', 'Titan visible cerca del planeta', 3),
('2024-05-28', 'Multiples divisiones en anillos', 3);

INSERT INTO observaciones (fecha, descripcion, planeta_id) VALUES
('2024-04-10', 'Fase creciente al 45%', 4);

INSERT INTO observaciones (fecha, descripcion, planeta_id) VALUES
('2024-03-30', 'Disco azul-verde pequeño', 5);