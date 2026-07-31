#include <stdio.h>

int main()
{
    int num1, num2, difference;

    printf("Enter number 1: ");
    scanf("%d", &num1);

    printf("Enter number 2: ");
    scanf("%d", &num2);

    difference = num1 - num2;

    if (difference == num1 || difference == num2)
    {
        printf("Difference is equal to  values %d\n", difference);
    }
    else
    {
        printf("Difference is not equal to any of the values entered\n");
    }

    return 0;
}