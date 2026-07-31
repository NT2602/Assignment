use sales;
#1
update orders set customer_id = 2 where order_id = 1;
#
select order_id, customer.customer_id,customer_name
from customer inner join orders on customer.customer_id = orders.customer_id;

#question2
select customer.customer_id, customer_name,order_id
from customer left join orders on orders.customer_id = customer.customer_id;

#question3
select a.employees_id, concat(a.last_name,'',a.first_name) as 'Employee Name', b.employees_id as 'Supervisor ID',concat(b.last_name,'',b.first_name) as 'Supervisor Name'
from employees a inner join employees b on a.supervisor_id = b.employees_id;

#question 4
select A.customer_id, A.customer_name,A.country
from customer A inner join customer B
on A.customer_id <> B.customer_id
where A.country = B.country;

#question 5
select order_id,customer_name,concat(first_name,'',last_name) EmployeeName,order_date
from employees E inner join orders O on E.employees_id = O.employees_id inner join customer C on C.customer_id = O.customer_id;
