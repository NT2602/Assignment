use bikestores;
#1
select first_name, last_name,email
from customers;

#2
select *
from customers
where state = "CA";

#3
select customer_id, first_name, last_name,email,phone,street,city,state,zip_code
from customers
order by first_name;

#4
select city , count(customer_id)  customer_count
from customers
where state ="CA"
group by city;

#5
select city
from customers
group by city
having count(customer_id) > 10;

#6
select product_name, model_year
from products
where list_price between 1000 and 2000;

#7
select first_name, email
from staffs
where active = 1;

#8
select product_name, brand_id
from products
where model_year = 2016 and list_price >1000;

#9 
select order_id,customer_id
from orders
where shipped_date is not null;

#10
select product_id, list_price, quantity
from order_Items
where quantity = 2 and discount > 0;

#11
select store_id, count(product_id) product_count
from stocks
group by store_id
order by product_count;

#12
select concat(first_name,' ', last_name) as customer_name,email
from customers
where email like '%@yahoo.com';

#13
select category_id, avg(list_price) avg_price
from products
group by category_id
having avg(list_price) > 500
order by avg_price desc;

#14
select brand_id, count(product_id) total_product
from products
group by brand_id
having count(product_id) > 2
order by total_product desc;







