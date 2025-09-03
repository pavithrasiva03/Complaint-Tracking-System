CREATE DATABASE complaintdb;
USE complaintdb;

CREATE TABLE complaints (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(15),
    description TEXT,
    status VARCHAR(20) DEFAULT 'Pending'
);

INSERT INTO complaints (name, email, phone, description)
VALUES ('Pavithra', 'pavithra@example.com', '9384302239', 'Internet not working');
