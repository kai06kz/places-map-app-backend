-- Create db
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'TESTDB')
    CREATE DATABASE TESTDB;
GO

USE TESTDB;
GO

-- Create table
CREATE TABLE favourite_place (
    id          BIGINT IDENTITY(1,1) PRIMARY KEY,  -- self-increment primary key
    place_id    VARCHAR(255) NOT NULL UNIQUE,        -- Google Place ID（unique）
    name        VARCHAR(500) NOT NULL,               -- place name
    address     VARCHAR(1000),                       -- location
    lat         FLOAT,                               -- lat
    lng         FLOAT,                               -- lny
    created_at  DATETIME2 DEFAULT GETDATE(),         -- create time
    updated_at  DATETIME2 DEFAULT GETDATE()          -- update time
);
GO

-- Insert moct data
INSERT INTO favourite_place (place_id, name, address, lat, lng)
VALUES 
    ('mockTest01', 'mockTest01', 'Kuala Lumpur City Centre', 3.1579, 101.7116),
    ('mockTest02', 'mockTest02', 'Bukit Nanas, Kuala Lumpur', 3.1528, 101.7037);
GO