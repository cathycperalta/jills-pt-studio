-- STUDION by Jills | Lokal testdata
-- Utbud och publicerade prisalternativ från studionbyjills.se och /kurser.
-- Konton, coacher, bokningar, betalningar och övriga schemafält är exempeldata.
-- Kör hela filen i samma SQL-konsol efter att Hibernate har skapat tabellerna.
-- Dublettkontroller använder befintliga namn, identiteter och relationer.
-- Kör filen i en lokal utvecklingsdatabas.
SET NAMES utf8mb4;
START TRANSACTION;

-- ============================================================
-- 1. Träningsformer
-- ============================================================

INSERT INTO class_type (name, active)
SELECT 'Reformer', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Reformer'))
);

SET @reformer = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('Reformer')));

INSERT INTO class_type (name, active)
SELECT 'Yoga', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Yoga'))
);

SET @yoga = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('Yoga')));

INSERT INTO class_type (name, active)
SELECT 'The Grind – Kombo', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Grind – Kombo'))
);

SET @grind_kombo = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Grind – Kombo')));

INSERT INTO class_type (name, active)
SELECT 'The Grind – Löpning', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Grind – Löpning'))
);

SET @grind_lop = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Grind – Löpning')));

INSERT INTO class_type (name, active)
SELECT 'The Grind – Styrka', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Grind – Styrka'))
);

SET @grind_styrka = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Grind – Styrka')));

INSERT INTO class_type (name, active)
SELECT 'HYBRIDX', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('HYBRIDX'))
);

SET @hybridx = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('HYBRIDX')));

INSERT INTO class_type (name, active)
SELECT 'The Sweat', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Sweat'))
);

SET @sweat = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('The Sweat')));

INSERT INTO class_type (name, active)
SELECT 'Personlig träning', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Personlig träning'))
);

SET @pt = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('Personlig träning')));

INSERT INTO class_type (name, active)
SELECT 'PT Small Group – Styrka', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('PT Small Group – Styrka'))
);

SET @small_styrka = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('PT Small Group – Styrka')));

INSERT INTO class_type (name, active)
SELECT 'PT Small Group – Flås', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('PT Small Group – Flås'))
);

SET @small_flas = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('PT Small Group – Flås')));

INSERT INTO class_type (name, active)
SELECT 'PT Small Group – Kombo', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('PT Small Group – Kombo'))
);

SET @small_kombo = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('PT Small Group – Kombo')));

INSERT INTO class_type (name, active)
SELECT 'Mammaträning – Nya Mammor', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning – Nya Mammor'))
);

SET @mamma_nya = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning – Nya Mammor')));

INSERT INTO class_type (name, active)
SELECT 'Mammaträning 2.0', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning 2.0'))
);

SET @mamma_forts = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning 2.0')));

INSERT INTO class_type (name, active)
SELECT 'Föräldraträning', TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_type
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Föräldraträning'))
);

SET @foraldrar = (SELECT id FROM class_type WHERE LOWER(TRIM(name)) = LOWER(TRIM('Föräldraträning')));

-- ============================================================
-- 2. Testkonton och coacher
-- ============================================================

INSERT INTO user_profile (keycloak_id, display_name)
SELECT 'demo-jills-kund', 'Alex Test'
WHERE NOT EXISTS (
    SELECT 1 FROM user_profile
    WHERE keycloak_id = 'demo-jills-kund'
);

SET @kund = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-kund');

INSERT INTO user_profile (keycloak_id, display_name)
SELECT 'demo-jills-coach', 'Sam Test'
WHERE NOT EXISTS (
    SELECT 1 FROM user_profile
    WHERE keycloak_id = 'demo-jills-coach'
);

SET @coachkonto = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-coach');

INSERT INTO user_profile (keycloak_id, display_name)
SELECT 'demo-jills-yoga', 'Robin Test'
WHERE NOT EXISTS (
    SELECT 1 FROM user_profile
    WHERE keycloak_id = 'demo-jills-yoga'
);

SET @yogakonto = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-yoga');

INSERT INTO coach_profile (user_profile_id, approval_status)
SELECT @coachkonto, 'APPROVED'
WHERE NOT EXISTS (
    SELECT 1 FROM coach_profile
    WHERE user_profile_id = @coachkonto
);

SET @coach = (SELECT id FROM coach_profile WHERE user_profile_id = @coachkonto);

INSERT INTO coach_profile_specialties (coach_profile_id, specialties)
SELECT @coach, 'Reformer'
WHERE NOT EXISTS (
    SELECT 1 FROM coach_profile_specialties
    WHERE coach_profile_id = @coach AND specialties = 'Reformer'
);

INSERT INTO coach_profile_specialties (coach_profile_id, specialties)
SELECT @coach, 'Personlig träning'
WHERE NOT EXISTS (
    SELECT 1 FROM coach_profile_specialties
    WHERE coach_profile_id = @coach AND specialties = 'Personlig träning'
);

INSERT INTO coach_profile (user_profile_id, approval_status)
SELECT @yogakonto, 'APPROVED'
WHERE NOT EXISTS (
    SELECT 1 FROM coach_profile
    WHERE user_profile_id = @yogakonto
);

SET @yogacoach = (SELECT id FROM coach_profile WHERE user_profile_id = @yogakonto);

INSERT INTO coach_profile_specialties (coach_profile_id, specialties)
SELECT @yogacoach, 'Yoga'
WHERE NOT EXISTS (
    SELECT 1 FROM coach_profile_specialties
    WHERE coach_profile_id = @yogacoach AND specialties = 'Yoga'
);

-- ============================================================
-- 3. Kurser och PT Small Group
-- ============================================================

-- Åtta veckor och tio platser används som testvärden.
-- PT Small Group och Reformerserien har fiktiva demotider och demopriser.

INSERT INTO class_series (name, price, max_participants)
SELECT 'Nya Mammor – mån/tors 09.30', 2500.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Nya Mammor – mån/tors 09.30'))
);

SET @kurs1 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Nya Mammor – mån/tors 09.30')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @mamma_nya, @coach, @kurs1, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-11 09:30:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 3) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @kurs1
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Mammaträning 2.0 – mån/tors 10.30', 2500.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning 2.0 – mån/tors 10.30'))
);

SET @kurs2 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning 2.0 – mån/tors 10.30')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @mamma_forts, @coach, @kurs2, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-11 10:30:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 3) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @kurs2
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Nya Mammor – tis/fre 09.30', 2500.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Nya Mammor – tis/fre 09.30'))
);

SET @kurs3 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Nya Mammor – tis/fre 09.30')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @mamma_nya, @coach, @kurs3, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-12 09:30:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 3) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @kurs3
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Mammaträning 2.0 – tis/fre 10.30', 2500.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning 2.0 – tis/fre 10.30'))
);

SET @kurs4 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Mammaträning 2.0 – tis/fre 10.30')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @mamma_forts, @coach, @kurs4, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-12 10:30:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 3) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @kurs4
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Föräldraträning – ons/fre 10.00', 2400.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Föräldraträning – ons/fre 10.00'))
);

SET @kurs5 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Föräldraträning – ons/fre 10.00')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @foraldrar, @coach, @kurs5, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 45 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-13 10:00:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n UNION ALL SELECT 2) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @kurs5
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Demo – PT Small Group Styrka', 1800.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – PT Small Group Styrka'))
);

SET @pt1 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – PT Small Group Styrka')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @small_styrka, @coach, @pt1, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-11 18:00:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @pt1
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Demo – PT Small Group Flås', 1800.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – PT Small Group Flås'))
);

SET @pt2 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – PT Small Group Flås')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @small_flas, @coach, @pt2, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-12 18:00:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @pt2
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Demo – PT Small Group Kombo', 1800.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – PT Small Group Kombo'))
);

SET @pt3 = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – PT Small Group Kombo')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @small_kombo, @coach, @pt3, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-13 18:00:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @pt3
      AND existing.start_time = dates.start_time
);

INSERT INTO class_series (name, price, max_participants)
SELECT 'Demo – Reformer, åtta tillfällen', 1800.00, 10
WHERE NOT EXISTS (
    SELECT 1 FROM class_series
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – Reformer, åtta tillfällen'))
);

SET @reformerkurs = (SELECT id FROM class_series WHERE LOWER(TRIM(name)) = LOWER(TRIM('Demo – Reformer, åtta tillfällen')));

INSERT INTO class_session
(class_type_id, coach_profile_id, class_series_id, start_time, end_time,
 max_participants, price, published)
SELECT @reformer, @coach, @reformerkurs, dates.start_time,
       DATE_ADD(dates.start_time, INTERVAL 50 MINUTE), 10, 0.00, TRUE
FROM (
         SELECT DATE_ADD('2027-01-16 11:00:00', INTERVAL (weeks.n * 7 + days.n) DAY) AS start_time
         FROM (
                  SELECT 0 AS n UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3
                  UNION ALL SELECT 4 UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7
              ) AS weeks
                  CROSS JOIN (SELECT 0 AS n) AS days
     ) AS dates
WHERE NOT EXISTS (
    SELECT 1 FROM class_session AS existing
    WHERE existing.class_series_id = @reformerkurs
      AND existing.start_time = dates.start_time
);

-- ============================================================
-- 4. Fristående pass
-- ============================================================

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @reformer, @coach, '2027-01-14 17:00:00', DATE_ADD('2027-01-14 17:00:00', INTERVAL 50 MINUTE), 8, 250.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @reformer AND start_time = '2027-01-14 17:00:00' AND class_series_id IS NULL
);

SET @dropin = (SELECT id FROM class_session WHERE class_type_id = @reformer AND start_time = '2027-01-14 17:00:00' AND class_series_id IS NULL);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @yoga, @yogacoach, '2027-01-14 18:00:00', DATE_ADD('2027-01-14 18:00:00', INTERVAL 50 MINUTE), 12, 195.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @yoga AND start_time = '2027-01-14 18:00:00' AND class_series_id IS NULL
);

SET @yogapass = (SELECT id FROM class_session WHERE class_type_id = @yoga AND start_time = '2027-01-14 18:00:00' AND class_series_id IS NULL);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @grind_kombo, @coach, '2027-01-14 18:00:00', DATE_ADD('2027-01-14 18:00:00', INTERVAL 50 MINUTE), 12, 250.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @grind_kombo AND start_time = '2027-01-14 18:00:00' AND class_series_id IS NULL
);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @grind_lop, @coach, '2027-01-15 17:00:00', DATE_ADD('2027-01-15 17:00:00', INTERVAL 50 MINUTE), 12, 250.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @grind_lop AND start_time = '2027-01-15 17:00:00' AND class_series_id IS NULL
);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @grind_styrka, @coach, '2027-01-15 18:00:00', DATE_ADD('2027-01-15 18:00:00', INTERVAL 50 MINUTE), 12, 250.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @grind_styrka AND start_time = '2027-01-15 18:00:00' AND class_series_id IS NULL
);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @hybridx, @coach, '2027-01-16 09:00:00', DATE_ADD('2027-01-16 09:00:00', INTERVAL 50 MINUTE), 12, 250.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @hybridx AND start_time = '2027-01-16 09:00:00' AND class_series_id IS NULL
);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @sweat, @coach, '2027-01-16 10:00:00', DATE_ADD('2027-01-16 10:00:00', INTERVAL 50 MINUTE), 12, 250.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @sweat AND start_time = '2027-01-16 10:00:00' AND class_series_id IS NULL
);

INSERT INTO class_session (class_type_id, coach_profile_id, start_time, end_time, max_participants, price, published)
SELECT @pt, @coach, '2027-01-16 13:00:00', DATE_ADD('2027-01-16 13:00:00', INTERVAL 50 MINUTE), 1, 850.00, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM class_session
    WHERE class_type_id = @pt AND start_time = '2027-01-16 13:00:00' AND class_series_id IS NULL
);

SET @ptpass = (SELECT id FROM class_session WHERE class_type_id = @pt AND start_time = '2027-01-16 13:00:00' AND class_series_id IS NULL);

-- ============================================================
-- 5. Prisalternativ
-- ============================================================

INSERT INTO price_option (name, description, price, validity_days, number_of_clips, active)
SELECT 'ALL IN', 'Månadspris. Gym och gruppträning utom PT Small Group. Tre månaders bindningstid.', 1900.00, NULL, NULL, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM price_option
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('ALL IN'))
);

INSERT INTO price_option (name, description, price, validity_days, number_of_clips, active)
SELECT 'GYM', 'Månadspris för gym. Tre månaders bindningstid.', 850.00, NULL, NULL, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM price_option
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('GYM'))
);

SET @gym = (SELECT id FROM price_option WHERE LOWER(TRIM(name)) = LOWER(TRIM('GYM')));

INSERT INTO price_option (name, description, price, validity_days, number_of_clips, active)
SELECT 'PROVA PÅ 3-klipp', 'Tre pass.', 450.00, NULL, 3, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM price_option
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('PROVA PÅ 3-klipp'))
);

INSERT INTO price_option (name, description, price, validity_days, number_of_clips, active)
SELECT '10-KLIPP PRESALE', 'Tio pass.', 1950.00, NULL, 10, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM price_option
    WHERE LOWER(TRIM(name)) = LOWER(TRIM('10-KLIPP PRESALE'))
);

SET @tio = (SELECT id FROM price_option WHERE LOWER(TRIM(name)) = LOWER(TRIM('10-KLIPP PRESALE')));

-- ============================================================
-- 6. Kundens medlemskap, klippkort och sparade pass
-- ============================================================

INSERT INTO membership (user_profile_id, price_option_id, start_date, end_date)
SELECT @kund, @gym, '2027-01-11', NULL
WHERE NOT EXISTS (
    SELECT 1 FROM membership
    WHERE user_profile_id = @kund AND price_option_id = @gym AND start_date = '2027-01-11'
);

SET @medlemskap = (SELECT id FROM membership WHERE user_profile_id = @kund AND price_option_id = @gym AND start_date = '2027-01-11');

INSERT INTO training_clip_card (user_profile_id, price_option_id, start_date, end_date, remaining_clips)
SELECT @kund, @tio, '2027-01-11', '2027-07-10', 9
WHERE NOT EXISTS (
    SELECT 1 FROM training_clip_card
    WHERE user_profile_id = @kund AND price_option_id = @tio AND start_date = '2027-01-11'
);

SET @kort = (SELECT id FROM training_clip_card WHERE user_profile_id = @kund AND price_option_id = @tio AND start_date = '2027-01-11');

INSERT INTO saved_class_sessions (user_profile_id, class_session_id)
SELECT @kund, @yogapass
WHERE NOT EXISTS (
    SELECT 1 FROM saved_class_sessions
    WHERE user_profile_id = @kund AND class_session_id = @yogapass
);

-- ============================================================
-- 7. Bokningar och betalningar
-- ============================================================

INSERT INTO booking (user_profile_id, class_session_id, booked_at, status, training_clip_card_id)
SELECT @kund, @dropin, '2027-01-11 08:00:00', 'CONFIRMED', @kort
WHERE NOT EXISTS (
    SELECT 1 FROM booking
    WHERE user_profile_id = @kund AND class_session_id = @dropin
);

INSERT INTO booking (user_profile_id, class_series_id, booked_at, status)
SELECT @kund, @kurs1, '2027-01-11 08:00:00', 'CONFIRMED'
WHERE NOT EXISTS (
    SELECT 1 FROM booking
    WHERE user_profile_id = @kund AND class_series_id = @kurs1
);

SET @bokning_kurs = (SELECT id FROM booking WHERE user_profile_id = @kund AND class_series_id = @kurs1);

INSERT INTO booking (user_profile_id, class_session_id, booked_at, status)
SELECT @kund, @ptpass, '2027-01-11 08:00:00', 'CANCELLED'
WHERE NOT EXISTS (
    SELECT 1 FROM booking
    WHERE user_profile_id = @kund AND class_session_id = @ptpass
);

SET @bokning_pt = (SELECT id FROM booking WHERE user_profile_id = @kund AND class_session_id = @ptpass);

INSERT INTO booking (user_profile_id, class_session_id, booked_at, status)
SELECT @kund, @yogapass, '2027-01-11 08:00:00', 'CONFIRMED'
WHERE NOT EXISTS (
    SELECT 1 FROM booking
    WHERE user_profile_id = @kund AND class_session_id = @yogapass
);

SET @bokning_yoga = (SELECT id FROM booking WHERE user_profile_id = @kund AND class_session_id = @yogapass);

INSERT INTO payment (training_clip_card_id, amount, status, paid_at, refunded_at)
SELECT @kort, 1950.00, 'PAID', '2027-01-11 08:01:00', NULL
WHERE NOT EXISTS (
    SELECT 1 FROM payment
    WHERE training_clip_card_id = @kort AND status = 'PAID' AND amount = 1950.00
);

INSERT INTO payment (membership_id, amount, status, paid_at, refunded_at)
SELECT @medlemskap, 850.00, 'PAID', '2027-01-11 08:01:00', NULL
WHERE NOT EXISTS (
    SELECT 1 FROM payment
    WHERE membership_id = @medlemskap AND status = 'PAID' AND amount = 850.00
);

INSERT INTO payment (booking_id, amount, status, paid_at, refunded_at)
SELECT @bokning_kurs, 2500.00, 'PAID', '2027-01-11 08:01:00', NULL
WHERE NOT EXISTS (
    SELECT 1 FROM payment
    WHERE booking_id = @bokning_kurs AND status = 'PAID' AND amount = 2500.00
);

INSERT INTO payment (booking_id, amount, status, paid_at, refunded_at)
SELECT @bokning_pt, 850.00, 'REFUNDED', '2027-01-11 08:01:00', '2027-01-11 09:00:00'
WHERE NOT EXISTS (
    SELECT 1 FROM payment
    WHERE booking_id = @bokning_pt AND status = 'REFUNDED' AND amount = 850.00
);

INSERT INTO payment (booking_id, amount, status, paid_at, refunded_at)
SELECT @bokning_yoga, 195.00, 'FAILED', NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM payment
    WHERE booking_id = @bokning_yoga AND status = 'FAILED' AND amount = 195.00
);

INSERT INTO payment (booking_id, amount, status, paid_at, refunded_at)
SELECT @bokning_yoga, 195.00, 'PENDING', NULL, NULL
WHERE NOT EXISTS (
    SELECT 1 FROM payment
    WHERE booking_id = @bokning_yoga AND status = 'PENDING' AND amount = 195.00
);

-- ============================================================
-- 8. Fem ytterligare kundprofiler
-- ============================================================

INSERT INTO user_profile (keycloak_id, display_name, bio)
SELECT profiles.keycloak_id, profiles.display_name, profiles.bio
FROM (
         SELECT 'demo-jills-kund-02' AS keycloak_id, 'Kim Test' AS display_name,
                'Tränar på gymmet.' AS bio
         UNION ALL SELECT 'demo-jills-kund-03', 'Nora Test', 'Tränar yoga och går en kurs.'
         UNION ALL SELECT 'demo-jills-kund-04', 'Elliot Test', 'Provar Reformer.'
         UNION ALL SELECT 'demo-jills-kund-05', 'Linn Test', 'Bokar personlig träning.'
         UNION ALL SELECT 'demo-jills-kund-06', 'Noah Test', NULL
     ) AS profiles
WHERE NOT EXISTS (
    SELECT 1 FROM user_profile
    WHERE user_profile.keycloak_id = profiles.keycloak_id
);

SET @kim = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-kund-02');
SET @nora = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-kund-03');
SET @elliot = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-kund-04');
SET @linn = (SELECT id FROM user_profile WHERE keycloak_id = 'demo-jills-kund-05');
SET @all_in = (SELECT id FROM price_option WHERE LOWER(TRIM(name)) = LOWER(TRIM('ALL IN')));
SET @prova_pa = (SELECT id FROM price_option WHERE LOWER(TRIM(name)) = LOWER(TRIM('PROVA PÅ 3-klipp')));

-- Kim har GYM och Nora har ALL IN.
INSERT INTO membership (user_profile_id, price_option_id, start_date, end_date)
SELECT choices.customer_id, choices.option_id, '2027-01-11', NULL
FROM (
         SELECT @kim AS customer_id, @gym AS option_id
         UNION ALL SELECT @nora, @all_in
     ) AS choices
WHERE NOT EXISTS (
    SELECT 1 FROM membership
    WHERE user_profile_id = choices.customer_id
      AND price_option_id = choices.option_id
      AND start_date = '2027-01-11'
);

-- Elliot har använt ett av sina tre klipp.
INSERT INTO training_clip_card
(user_profile_id, price_option_id, start_date, end_date, remaining_clips)
SELECT @elliot, @prova_pa, '2027-01-11', NULL, 2
WHERE NOT EXISTS (
    SELECT 1 FROM training_clip_card
    WHERE user_profile_id = @elliot AND price_option_id = @prova_pa
      AND start_date = '2027-01-11'
);

SET @elliots_kort = (
    SELECT id FROM training_clip_card
    WHERE user_profile_id = @elliot AND price_option_id = @prova_pa
      AND start_date = '2027-01-11'
);

INSERT INTO booking (user_profile_id, class_session_id, booked_at, status, training_clip_card_id)
SELECT @elliot, @dropin, '2027-01-11 08:15:00', 'CONFIRMED', @elliots_kort
WHERE NOT EXISTS (
    SELECT 1 FROM booking WHERE user_profile_id = @elliot AND class_session_id = @dropin
);

INSERT INTO booking (user_profile_id, class_series_id, booked_at, status)
SELECT @nora, @kurs1, '2027-01-11 08:15:00', 'CONFIRMED'
WHERE NOT EXISTS (
    SELECT 1 FROM booking WHERE user_profile_id = @nora AND class_series_id = @kurs1
);

INSERT INTO saved_class_sessions (user_profile_id, class_session_id)
SELECT @nora, @yogapass
WHERE NOT EXISTS (
    SELECT 1 FROM saved_class_sessions WHERE user_profile_id = @nora AND class_session_id = @yogapass
);

-- Linn bokar det individuella PT-passet där Alex har avbokat.
INSERT INTO booking (user_profile_id, class_session_id, booked_at, status)
SELECT @linn, @ptpass, '2027-01-11 09:30:00', 'CONFIRMED'
WHERE NOT EXISTS (
    SELECT 1 FROM booking WHERE user_profile_id = @linn AND class_session_id = @ptpass
);

-- Noah är ny kund med tom boknings- och köphistorik.

-- ============================================================
-- 9. Rum
-- ============================================================

INSERT INTO room (name, description, capacity)
SELECT rooms.name, rooms.description, rooms.capacity
FROM (
         SELECT 'Reformersalen' AS name, 'Sal för reformerträning.' AS description, 20 AS capacity
         UNION ALL SELECT 'Yogasalen', 'Sal för yoga.', 35
         UNION ALL SELECT 'Stora salen', 'Träningssal.', 50
         UNION ALL SELECT 'Lilla salen', 'Träningssal.', 15
         UNION ALL SELECT 'Mellansalen', 'Träningssal.', 25
         UNION ALL SELECT 'Vardagsrummet', 'Reception och lounge.', 80
         UNION ALL SELECT 'Gymmet', 'Yta för gymträning.', 100
     ) AS rooms
WHERE NOT EXISTS (
    SELECT 1 FROM room WHERE LOWER(TRIM(room.name)) = LOWER(TRIM(rooms.name))
);

SET @reformer_room = (SELECT id FROM room WHERE LOWER(TRIM(name)) = LOWER(TRIM('Reformersalen')));
SET @yoga_room = (SELECT id FROM room WHERE LOWER(TRIM(name)) = LOWER(TRIM('Yogasalen')));

-- Koppla testpassen till sina rum.
UPDATE class_session
SET room_id = @reformer_room
WHERE id = @dropin AND room_id IS NULL;

UPDATE class_session
SET room_id = @yoga_room
WHERE id = @yogapass AND room_id IS NULL;

-- ============================================================
-- 10. Rumsreservation
-- ============================================================

-- Underhåll i Reformersalen före kvällens pass.
INSERT INTO room_booking (room_id, start_time, end_time, reason)
SELECT @reformer_room, '2027-01-14 12:00:00', '2027-01-14 13:00:00', 'Underhåll'
WHERE NOT EXISTS (
    SELECT 1 FROM room_booking
    WHERE room_id = @reformer_room
      AND start_time = '2027-01-14 12:00:00'
      AND end_time = '2027-01-14 13:00:00'
);

-- ============================================================
-- 11. Närvaro
-- ============================================================

-- Alex deltog vid första kurstillfället och var frånvarande vid det andra.
SET @first_course_session = (
    SELECT id FROM class_session
    WHERE class_series_id = @kurs1
    ORDER BY start_time, id
    LIMIT 1
);

SET @second_course_session = (
    SELECT id FROM class_session
    WHERE class_series_id = @kurs1
    ORDER BY start_time, id
    LIMIT 1 OFFSET 1
);

INSERT INTO attendance (booking_id, class_session_id, present)
SELECT @bokning_kurs, @first_course_session, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM attendance
    WHERE booking_id = @bokning_kurs
      AND class_session_id = @first_course_session
);

INSERT INTO attendance (booking_id, class_session_id, present)
SELECT @bokning_kurs, @second_course_session, FALSE
WHERE NOT EXISTS (
    SELECT 1 FROM attendance
    WHERE booking_id = @bokning_kurs
      AND class_session_id = @second_course_session
);

COMMIT;

-- Visa träningsformer, priser, kurstillfällen och testkunder i databasen.
SELECT name FROM class_type ORDER BY name;
SELECT name, price, number_of_clips FROM price_option ORDER BY name;
SELECT series.name, COUNT(session.id) AS antal_tillfallen
FROM class_series AS series
         LEFT JOIN class_session AS session ON session.class_series_id = series.id
GROUP BY series.id, series.name
ORDER BY series.name;

SELECT display_name, bio
FROM user_profile
WHERE keycloak_id LIKE 'demo-jills-kund%'
ORDER BY keycloak_id;
