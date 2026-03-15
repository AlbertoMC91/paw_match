-- ============================================================
-- PawMatch — Limpieza de cuentas de prueba + seed de mascotas
-- Conservar: id_cuenta=14 (usuario@pawmatch.com)
--            id_cuenta=15 (protectora@pawmatch.com, id_protectora=6)
-- Eliminar:  id_cuenta 1..13 y todos sus datos asociados
-- ============================================================

SET FOREIGN_KEY_CHECKS = 0;

-- 1. Mensajes (dependen de matches)
DELETE FROM mensajes
WHERE id_match IN (
    SELECT id_match FROM matches
    WHERE id_usuario IN (1,2,3,4,5,6,7,8)
       OR id_mascota IN (SELECT id_mascota FROM mascotas WHERE id_protectora IN (1,2,3,4,5))
);

-- 2. Matches
DELETE FROM matches
WHERE id_usuario IN (1,2,3,4,5,6,7,8)
   OR id_mascota IN (SELECT id_mascota FROM mascotas WHERE id_protectora IN (1,2,3,4,5));

-- 3. Me gusta
DELETE FROM me_gusta
WHERE id_usuario IN (1,2,3,4,5,6,7,8)
   OR id_mascota IN (SELECT id_mascota FROM mascotas WHERE id_protectora IN (1,2,3,4,5));

-- 4. Notificaciones
DELETE FROM notificaciones
WHERE id_usuario   IN (1,2,3,4,5,6,7,8)
   OR id_protectora IN (1,2,3,4,5);

-- 5. Perfiles de mascotas eliminadas
DELETE FROM perfiles_mascotas
WHERE id_mascota IN (SELECT id_mascota FROM mascotas WHERE id_protectora IN (1,2,3,4,5));

-- 6. Mascotas de protectoras eliminadas
DELETE FROM mascotas WHERE id_protectora IN (1,2,3,4,5);

-- 7. Perfiles de protectoras eliminadas
DELETE FROM perfiles_protectoras WHERE id_protectora IN (1,2,3,4,5);

-- 8. Perfiles de usuarios eliminados
DELETE FROM perfiles_usuarios WHERE id_usuario IN (1,2,3,4,5,6,7,8);

-- 9. Protectoras
DELETE FROM protectoras WHERE id_protectora IN (1,2,3,4,5);

-- 10. Usuarios
DELETE FROM usuarios WHERE id_usuario IN (1,2,3,4,5,6,7,8);

-- 11. Cuentas
DELETE FROM cuentas WHERE id_cuenta IN (1,2,3,4,5,6,7,8,9,10,11,12,13);

SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================
-- SEED: 8 mascotas para protectora@pawmatch.com (id_protectora=6)
-- ============================================================

INSERT INTO mascotas (nombre, especie, tamano, edad, descripcion, foto, latitud, longitud, id_protectora) VALUES
(
  'Max',
  'Galgo Español',
  'GRANDE', 3,
  'Max fue rescatado tras años en carreras ilegales. Es un perro tranquilo y muy afectuoso que disfruta de los paseos largos y descansar en casa. Se adapta bien a pisos si se le da ejercicio diario.',
  'https://images.unsplash.com/photo-1541364983171-a8ba01e95cfc?auto=format&fit=crop&w=800&q=80',
  40.4168, -3.7038, 6
),
(
  'Luna',
  'Husky Siberiano',
  'GRANDE', 2,
  'Luna es una husky llena de energía y personalidad. Le encanta jugar al aire libre y necesita ejercicio diario. Muy inteligente y sociable, ideal para familias activas con espacio.',
  'https://images.unsplash.com/photo-1605568427561-40dd23c2acea?auto=format&fit=crop&w=800&q=80',
  40.4200, -3.7100, 6
),
(
  'Thor',
  'Dogo Argentino',
  'GRANDE', 4,
  'Thor es un dogo noble y protector. A pesar de su imponente presencia, es muy cariñoso con su familia. Necesita un propietario con experiencia en razas grandes y carácter fuerte.',
  'https://images.unsplash.com/photo-1587300003488-ac8f5f5b0f13?auto=format&fit=crop&w=800&q=80',
  40.4100, -3.6900, 6
),
(
  'Nala',
  'Boxer',
  'MEDIANO', 2,
  'Nala es una boxer juguetona e incansable. Le encantan los niños y es muy leal a sus dueños. Busca un hogar activo donde pueda correr y recibir mucho afecto.',
  'https://images.unsplash.com/photo-1543466835-00a7240e95c6?auto=format&fit=crop&w=800&q=80',
  40.4250, -3.6950, 6
),
(
  'Bruno',
  'Pastor Alemán',
  'GRANDE', 5,
  'Bruno es un pastor alemán con entrenamiento básico. Muy inteligente y fiel, perfecto para familias. Le gustan los retos mentales y los paseos en montaña. Convive bien con niños mayores.',
  'https://images.unsplash.com/photo-1568572933382-74d440642117?auto=format&fit=crop&w=800&q=80',
  40.4050, -3.7150, 6
),
(
  'Cleo',
  'Beagle',
  'PEQUENO', 1,
  'Cleo es una cachorrita de beagle curiosa y adorable. Todavía está en plena etapa de aprendizaje. Necesita paciencia y constancia. Se lleva bien con otros perros y le encanta explorar.',
  'https://images.unsplash.com/photo-1505628346881-b72b27e84530?auto=format&fit=crop&w=800&q=80',
  40.4300, -3.7200, 6
),
(
  'Ares',
  'Rottweiler',
  'GRANDE', 3,
  'Ares es un rottweiler equilibrado y tranquilo. Fue socializado desde cachorro y se lleva bien con otros animales. Busca una familia que le dé estabilidad, ejercicio y cariño constante.',
  'https://images.unsplash.com/photo-1567119094693-4c5d36aa47c3?auto=format&fit=crop&w=800&q=80',
  40.4080, -3.7080, 6
),
(
  'Mia',
  'Labrador Retriever',
  'MEDIANO', 4,
  'Mia es una labrador dulce y muy equilibrada. Perfecta para familias con niños pequeños. Le encanta el agua y los juegos de buscar. Está vacunada, esterilizada y lista para su nuevo hogar.',
  'https://images.unsplash.com/photo-1611930022073-b7a4ba5fcccd?auto=format&fit=crop&w=800&q=80',
  40.4180, -3.6980, 6
);

-- ============================================================
-- Perfiles extendidos para cada mascota recién insertada
-- ============================================================

-- Obtenemos los IDs insertados mediante el nombre (son únicos en esta protectora)
INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Rescatado de carreras ilegales a los 2 años. Rehabilitado durante 6 meses en nuestra protectora.',
  1, 1,
  'Jardín o acceso a espacios abiertos. Sin niños menores de 6 años.',
  1, 1, 0,
  id_mascota FROM mascotas WHERE nombre = 'Max' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Llegó a nosotros tras el traslado de su familia al extranjero. Siempre ha vivido en casa.',
  1, 0,
  'Casa con jardín o zona de ejercicio cercana. Familia activa.',
  1, 0, 1,
  id_mascota FROM mascotas WHERE nombre = 'Luna' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Abandonado al cumplir 3 años. Llegó asustado pero ha mejorado mucho con el equipo.',
  1, 1,
  'Adoptante con experiencia en razas grandes. Sin otros animales pequeños.',
  1, 0, 0,
  id_mascota FROM mascotas WHERE nombre = 'Thor' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Entregada por su dueño al no poder mantenerla. Es muy sociable y no tiene traumas.',
  1, 1,
  'Familia con tiempo para dedicarle. Espacio suficiente para correr.',
  1, 1, 1,
  id_mascota FROM mascotas WHERE nombre = 'Nala' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Ex perro de trabajo que fue donado al retirarse. Obediente y equilibrado.',
  1, 1,
  'Adoptante responsable. Preferiblemente con experiencia. Sin niños menores de 8 años.',
  1, 0, 1,
  id_mascota FROM mascotas WHERE nombre = 'Bruno' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Encontrada sola en la calle con apenas 3 meses. Está creciendo sana y feliz en la protectora.',
  1, 0,
  'Familia paciente y constante. Primera vacuna completa al llegar.',
  1, 1, 1,
  id_mascota FROM mascotas WHERE nombre = 'Cleo' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Socializado desde cachorro. Su dueño falleció y fue entregado por la familia.',
  1, 1,
  'Adoptante sereno y con carácter. Experiencia previa con perros grande valorada.',
  1, 1, 0,
  id_mascota FROM mascotas WHERE nombre = 'Ares' AND id_protectora = 6;

INSERT INTO perfiles_mascotas (historia, vacunado, esterilizado, requisitos_adopcion, sociable_con_perros, sociable_con_gatos, sociable_con_ninos, id_mascota)
SELECT
  'Entregada por una familia que se mudó a un piso sin mascotas. Perfectamente adiestrada.',
  1, 1,
  'Cualquier hogar con amor. Ideal para primera adopción.',
  1, 1, 1,
  id_mascota FROM mascotas WHERE nombre = 'Mia' AND id_protectora = 6;

-- ============================================================
-- Verificación final
-- ============================================================
SELECT 'CUENTAS RESTANTES:' AS info;
SELECT id_cuenta, correo, rol FROM cuentas ORDER BY id_cuenta;

SELECT 'MASCOTAS INSERTADAS:' AS info;
SELECT m.id_mascota, m.nombre, m.especie, m.tamano, m.edad FROM mascotas m WHERE m.id_protectora = 6 ORDER BY m.id_mascota;
