#include <stdio.h>

int main()
{
    int basic_salary = 12000, hra = 150, ta = 120, others = 450;
    float da, pf, it, net_salary;

    da = 0.12 * basic_salary;
    pf = 0.14 * basic_salary;
    it = 0.15 * basic_salary;

    net_salary = basic_salary + da + hra + ta + others - (pf + it);

    printf("Net Salary = %.2f", net_salary);

    return 0;
}