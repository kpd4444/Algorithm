-- 코드를 입력하세요
select ANIMAL_ID, NAME
from ANIMAL_INS
where name like "%EL%" and ANIMAL_TYPE = 'Dog'
order by NAME asc, ANIMAL_ID asc;