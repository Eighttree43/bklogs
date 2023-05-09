# 员工奖金
# https://leetcode.cn/problems/employee-bonus/
# @author Eighttree
# @since 2023/5/5 10:33

select e.name, b.bonus
from Employee e
         left join Bonus b on e.empId = b.empId
where b.bonus < 1000
   or b.bonus is null
