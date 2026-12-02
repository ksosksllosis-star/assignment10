CREATE TABLE IF NOT EXISTS PUBLIC.TAXI (
    id INT PRIMARY KEY,
    plate VARCHAR(20) NOT NULL UNIQUE,
    brand VARCHAR(100) NOT NULL,
    rating DECIMAL(3, 2) NOT NULL,
    taxi_type VARCHAR(20) NOT NULL,
    discount_percent INT,
    has_water BOOLEAN
);