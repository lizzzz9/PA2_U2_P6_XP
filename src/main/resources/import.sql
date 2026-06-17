INSERT INTO estudiante (
    estu_id,
    estu_nombre,
    estu_apellido,
    estu_fecha_nacimiento,
    estu_genero
)
VALUES (
    nextval('seq_estudiante'),
    'Ximena',
    'Pulupa',
    '1999-09-19',
    'Femenino'
);