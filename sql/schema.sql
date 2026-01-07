
-- MySQL schema for Online Cake Shop
CREATE DATABASE IF NOT EXISTS online_cake_shop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE online_cake_shop;

CREATE TABLE users (
    userId INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(100),
    email VARCHAR(100),
    role ENUM('Customer','Admin') DEFAULT 'Customer'
);

CREATE TABLE categories (
    categoryId INT PRIMARY KEY AUTO_INCREMENT,
    categoryName VARCHAR(100)
);

CREATE TABLE cakes (
    cakeId INT PRIMARY KEY AUTO_INCREMENT,
    categoryId INT,
    name VARCHAR(100),
    flavor VARCHAR(50),
    size VARCHAR(20),
    price DECIMAL(10,2),
    stock INT,
    FOREIGN KEY (categoryId) REFERENCES categories(categoryId) ON DELETE SET NULL
);

CREATE TABLE orders (
    orderId INT PRIMARY KEY AUTO_INCREMENT,
    userId INT,
    orderDate TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deliveryAddress VARCHAR(200),
    status ENUM('Pending','Preparing','Out for Delivery','Delivered','Cancelled') DEFAULT 'Pending',
    FOREIGN KEY (userId) REFERENCES users(userId) ON DELETE CASCADE
);

CREATE TABLE order_items (
    orderItemId INT PRIMARY KEY AUTO_INCREMENT,
    orderId INT,
    cakeId INT,
    quantity INT,
    customMessage VARCHAR(200),
    price DECIMAL(10,2),
    FOREIGN KEY (orderId) REFERENCES orders(orderId) ON DELETE CASCADE,
    FOREIGN KEY (cakeId) REFERENCES cakes(cakeId) ON DELETE SET NULL
);
