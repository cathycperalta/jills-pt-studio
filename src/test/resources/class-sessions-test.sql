INSERT INTO class_type (name, active)
VALUES ('Reformer', TRUE);

INSERT INTO class_session
(class_type_id, start_time, end_time, max_participants, price, published)
SELECT id, TIMESTAMP '2027-01-14 17:00:00', TIMESTAMP '2027-01-14 17:50:00',
       8, 250.00, TRUE
FROM class_type
WHERE name = 'Reformer';