create database sms;
use sms;

create table customers(
	customer_id int auto_increment primary key,
    customer_name varchar(255) not null
);

create table employees(
	employee_id int auto_increment primary key,
    employee_name varchar(255) not null,
    salary decimal(10,2) not null,
    supervisor_id int, 
    foreign key (supervisor_id) references employees(employee_id)
    );
    
create table products (
	product_id int auto_increment primary key,
    product_name varchar(255) not null,
    list_price decimal(10,2) not null
    );

create table orders(
	order_id int auto_increment primary key,
    order_date date not null,
    customer_id int not null,
    employee_id int not null,
    total decimal(10,2),
    foreign key (customer_id) references customers(customer_id),
    foreign key (employee_id) references employees(employee_id) 
    );

create table lineitems(
	order_id int not null,
    product_id int not null,
    quantity int not null,
    price decimal(10,2),
    foreign key (order_id) references orders(order_id),
    foreign key (product_id) references products(product_id)
    );
    
INSERT INTO customers(customer_name) VALUES
('Nguyen Van An'),
('Tran Thi Bich'),
('Le Hoang Nam'),
('Pham Minh Thu'),
('Vo Quoc Dat');

-- 2. EMPLOYEES
INSERT INTO employees(employee_name, salary, supervisor_id) VALUES
('Manager A', 2500.00, NULL),
('Staff B', 1200.00, 1),
('Staff C', 1300.00, 1),
('Staff D', 1100.00, 1),
('Staff E', 1150.00, 1);

-- 3. PRODUCTS
INSERT INTO products(product_name, list_price) VALUES
('Laptop Dell', 1500.00),
('Mouse Logitech', 25.00),
('Keyboard Razer', 80.00),
('Monitor Samsung', 300.00),
('USB Kingston', 20.00);

-- 4. ORDERS
INSERT INTO orders(order_date, customer_id, employee_id, total) VALUES
('2026-04-01', 1, 2, 0),
('2026-04-02', 2, 3, 0),
('2026-04-03', 1, 4, 0),
('2026-04-04', 3, 2, 0),
('2026-04-05', 4, 5, 0);

-- 5. LINEITEMS
INSERT INTO lineitems(order_id, product_id, quantity, price) VALUES
(1,1,1,1500.00),
(1,2,2,25.00),

(2,3,1,80.00),
(2,5,3,20.00),

(3,4,2,300.00),

(4,2,1,25.00),
(4,5,2,20.00),

(5,1,1,1500.00),
(5,3,1,80.00);

/*1) List all customers consist of customer id, customer name in the database, returns a 
list with all customers in the order table. */ 
delimiter //
create procedure getcustomersinorders()
begin
    select distinct c.customer_id, c.customer_name 
    from customers c
    left join orders o on c.customer_id = o.customer_id;
end //
delimiter ;

call getcustomersinorders();
select * from customers;

/*2) List all orders consist of order id, order date, customer id, employee id, total for a 
customer, returns a list with all the orders for a given customer id.*/
delimiter //
create procedure getordersbycustomer(in p_customer_id int)
begin
    select order_id, order_date, customer_id, employee_id, total
    from orders
    where customer_id = p_customer_id;
end //
delimiter ;

call getordersbycustomer(1);
select * from orders;

/*3) List all line items for an order, returns a list with all line items for a given order id. */
delimiter //
create procedure getlineitemsbyorder(in p_order_id int)
begin
    select order_id, product_id, quantity, price
    from lineitems
    where order_id = p_order_id;
end //
delimiter ;

call getlineitemsbyorder(1);
select * from lineitems;

/*4) Compute order total (quantity * price) from the line items for a given order id. You 
must use an User Define Function. */
delimiter //
create function computeordertotal(f_order_id int) 
returns decimal(10,2) reads sql data
begin
    declare v_total decimal(10,2);
    
    select sum(quantity * price) into v_total
    from lineitems
    where order_id = f_order_id;
    
    return v_total;
end //
delimiter ;
select computeordertotal(1);
select * from lineitems;

/*5) Add a customer into the database, you must use a Stored Procedure. */
delimiter //
create procedure addcustomer(in p_customer_name varchar(255))
begin
    insert into customers (customer_name) 
    values (p_customer_name);
end //
delimiter ;

call addcustomer('Huynh Ngoc Thanh');
select * from customers;

/*6) Delete a customer from the database, make sure to also delete Orders and LineItem 
for the deleted customer. You must use a Stored Procedure. */
delimiter //
create procedure deletecustomer(in p_customer_id int)
begin
    delete from lineitems 
    where order_id in (select order_id from orders where customer_id = p_customer_id);

    delete from orders 
    where customer_id = p_customer_id;

    delete from customers 
    where customer_id = p_customer_id;
end //
delimiter ;

call deletecustomer(6);
select * from customer;

/*7) Update a customer in the database, you must use a Stored Procedure. */
delimiter //
create procedure updatecustomer(in p_customer_id int, in p_new_name varchar(255))
begin
    update customers 
    set customer_name = p_new_name 
    where customer_id = p_customer_id;
end //
delimiter ;

call updatecustomer(7,'NgocThanh');
select * from customer;

/*8) Create an order into the database. */
delimiter //
create procedure createorder(in p_order_date date, in p_customer_id int, in p_employee_id int)
begin
    insert into orders (order_date, customer_id, employee_id, total) 
    values (p_order_date, p_customer_id, p_employee_id, 0);
end //
delimiter ;

call createorder('2026-04-17',7,2);
select * from orders;

/*9) Create a LineItem into the database. */
delimiter //
create procedure createlineitem(in p_order_id int, in p_product_id int, in p_quantity int, in p_price decimal(10,2))
begin
    insert into lineitems (order_id, product_id, quantity, price) 
    values (p_order_id, p_product_id, p_quantity, p_price);
end //
delimiter ;

call createlineitem(6,2,1,100.00);
select * from lineitems;

/*10) Update an order total into the database. */
delimiter //
create trigger afterlineiteminsert
after insert on lineitems
for each row
begin
    update orders 
    set total = computeordertotal(new.order_id)
    where order_id = new.order_id;
end //
delimiter ;
SELECT * FROM orders WHERE order_id = 2;
INSERT INTO lineitems(order_id, product_id, quantity, price)
VALUES (2,3,1,80);