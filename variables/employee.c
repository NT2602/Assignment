#include <stdio.h>

int main()
{

    int age;
    float salary;

    printf("Enter your age and salary: ");
    scanf("%d%f", &age, &salary);

    printf("Age: %d\n", age);
    printf("Salary: %f\n", salary);

    return 0;
}