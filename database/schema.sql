CREATE TABLE users (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    name VARCHAR2(100),
    email VARCHAR2(100) UNIQUE,
    password VARCHAR2(255),
    role VARCHAR2(20),

    PRIMARY KEY(id)
);

CREATE TABLE products (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    name VARCHAR2(200),
    description CLOB,
    category VARCHAR2(100),
    image_url VARCHAR2(500),
    price NUMBER,
    stock NUMBER,

    PRIMARY KEY(id)
);

CREATE TABLE cart (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    user_id NUMBER,
    product_id NUMBER,
    quantity NUMBER,

    PRIMARY KEY(id),

    CONSTRAINT fk_cart_user
    FOREIGN KEY(user_id)
    REFERENCES users(id),

    CONSTRAINT fk_cart_product
    FOREIGN KEY(product_id)
    REFERENCES products(id)
);

CREATE TABLE orders (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    user_id NUMBER,
    total_amount NUMBER,
    order_status VARCHAR2(50),
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY(id),

    CONSTRAINT fk_order_user
    FOREIGN KEY(user_id)
    REFERENCES users(id)
);

CREATE TABLE order_items (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    order_id NUMBER,
    product_id NUMBER,
    quantity NUMBER,
    price NUMBER,

    PRIMARY KEY(id),

    CONSTRAINT fk_item_order
    FOREIGN KEY(order_id)
    REFERENCES orders(id),

    CONSTRAINT fk_item_product
    FOREIGN KEY(product_id)
    REFERENCES products(id)
);

CREATE TABLE wishlist (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    user_id NUMBER,
    product_id NUMBER,

    PRIMARY KEY(id)
);

CREATE TABLE reviews (

    id NUMBER GENERATED ALWAYS AS IDENTITY,
    user_id NUMBER,
    product_id NUMBER,
    rating NUMBER,
    comment VARCHAR2(500),

    PRIMARY KEY(id)
);