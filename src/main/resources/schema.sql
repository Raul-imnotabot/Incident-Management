-- Create database
CREATE DATABASE IF NOT EXISTS incident_management;

-- Use the database
USE incident_management;

-- Create technicians table
CREATE TABLE IF NOT EXISTS technician (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    specialization VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL
);

-- Create incidents table
CREATE TABLE IF NOT EXISTS incident (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    priority VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    technician_id INT,
    creation_date DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (technician_id) REFERENCES technician(id)
);