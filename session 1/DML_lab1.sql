use sales;

Insert into customer (customer_name, contact_name, address, city, postal_code, country)
values ('Trần Bình', 'Trọng', 'Quận 8', 'HCM', 70000, 'VN'),
('Tran Bao', 'An', 'Bình Thạnh', 'HCM', 70000, 'VN'),
('Tasty', 'Finn', 'Streetroad 19B', 'Liverpool', 'L1 0AA', 'UK');
# Question 1
SELECT customer_id, customer_name, contact_name
,address, city, postal_code, country
FROM customer;

#Question 2
SELECT DISTINCT country
FROM customer;

#Question 3
SELECT *
FROM customer
WHERE country = 'VN';

#Question 4
SELECT country, COUNT(customer_id) NumberOfCustomers
FROM customer
GROUP BY country;

#Question 5
SELECT country, COUNT(customer_id) NumberOfCustomers
FROM customer
GROUP BY country
HAVING COUNT(customer_id) >= 2;

#Question 6
select customer_id, customer_name,country
from customer
order by customer_name