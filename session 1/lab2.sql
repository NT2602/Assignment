create database BikeStores;
use BikeStores;
Create table staffs(
	staff_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(255),
    phone VARCHAR(25),
    active TINYINT,
    store_id INT,
    manager_id INT,
    FOREIGN KEY (store_id) REFERENCES stores(store_id),
    FOREIGN KEY (manager_id) REFERENCES staffs(staff_id)
    );
Create table stores(
	store_id INT AUTO_INCREMENT PRIMARY KEY,
    store_name VARCHAR(25),
    phone VARCHAR(25),
    email VARCHAR(255),
    street VARCHAR(255),
    city VARCHAR(255),
    state VARCHAR(10),
    zip_code VARCHAR(5)
    );
    
Create table customers(
	customer_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    phone VARCHAR(25),
    email VARCHAR(255),
    street VARCHAR(255),
    city VARCHAR(50),
    state VARCHAR(25),
    zip_code VARCHAR(5)
    );
    
create table orders(
	order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    order_status TINYINT,
    order_date DATE,
    required_date DATE,
    shipped_date DATE,
    store_id INT,
    staff_id INT,
    FOREIGN KEY (store_id) REFERENCES stores(store_id),
    FOREIGN KEY (staff_id) REFERENCES staffs(staff_id),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
    );
    
create table order_Items(
	order_id INT,
    item_id INT,
    product_id INT,
    quantity INT,
    list_price DECIMAL(10,2),
    discount decimal(4,2),
    foreign key (order_id)  REFERENCES orders(order_id),
    foreign key (product_id) references products(product_id)
);

create table products(
	product_id INT auto_increment primary key,
    product_name VARCHAR(255),
    brand_id INT,
    category_id INT,
    model_year SMALLINT,
    list_price DECIMAL(10,2),
    foreign key (brand_id) references brands(brand_id),
    foreign key (category_id) references categories(category_id)
);

create table stocks(
	store_id INT,
    product_id INT,
    quantity INT,
    foreign key (store_id) references stores(store_id),
    foreign key (product_id) references products(product_id)
);

create table brands(
	brand_id INT AUTO_INCREMENT PRIMARY KEY,
    brand_name VARCHAR(255)
);

create table categories (
	category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(255)
);



