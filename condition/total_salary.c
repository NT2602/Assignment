#include <stdio.h>

int main()
{
    float salary, total;
    char grade;

    printf("Enter salary of employee: ");
    scanf("%f", &salary);

    printf("Enter grade of employee:(A,B,C) ");
    scanf(" %c", &grade);

    if (grade == 'A' || grade == 'a')
        total = salary + 300;
    else if (grade == 'B' || grade == 'b')
        total = salary + 200;
    else
        total = salary + 100;

    printf("Total Salary = %f", total);

    return 0;
}