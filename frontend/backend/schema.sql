CREATE TABLE products (
    id NUMBER GENERATED ALWAYS AS IDENTITY,
    name VARCHAR2(255),
    description VARCHAR2(1000),
    category VARCHAR2(100),
    image_url VARCHAR2(500),
    price NUMBER,
    stock NUMBER
);

CREATE TABLE users (
    id NUMBER GENERATED ALWAYS AS IDENTITY,
    name VARCHAR2(255),
    email VARCHAR2(255),
    password VARCHAR2(255),
    role VARCHAR2(50)
);