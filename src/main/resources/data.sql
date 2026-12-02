INSERT INTO PUBLIC.TAXI
(id, plate, brand, rating, taxi_type, discount_percent, has_water)
SELECT 1, '09 677 RFB', 'Hyundai', 4.2, 'Economy', 10, NULL
WHERE NOT EXISTS (SELECT 1 FROM PUBLIC.TAXI WHERE id = 1);

INSERT INTO PUBLIC.TAXI
(id, plate, brand, rating, taxi_type, discount_percent, has_water)
SELECT 2, '02 327 BVZ', 'Mercedes', 4.9, 'Luxury', NULL, TRUE
WHERE NOT EXISTS (SELECT 1 FROM PUBLIC.TAXI WHERE id = 2);

INSERT INTO PUBLIC.TAXI
(id, plate, brand, rating, taxi_type, discount_percent, has_water)
SELECT 3, '01 456 ABC', 'Toyota', 4.6, 'Economy', 5, NULL
WHERE NOT EXISTS (SELECT 1 FROM PUBLIC.TAXI WHERE id = 3);