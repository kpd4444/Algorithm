-- 코드를 입력하세요
select p.PRODUCT_CODE, sum(p.price * o.SALES_AMOUNT) as `SALES`
from PRODUCT p
join OFFLINE_SALE o on p.PRODUCT_ID = o.PRODUCT_ID
group by p.PRODUCT_CODE
order by `SALES` desc, p.PRODUCT_CODE;