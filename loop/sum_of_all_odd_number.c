#include <stdio.h>

int main()
{
    int num1, num2, i, sum = 0;

    printf("Enter numbers 1: ");
    scanf("%d", &num1);
    printf("Enter numbers 2: ");
    scanf("%d", &num2);

    for (i = num1; i <= num2; i++)
    {
        if (i % 2 != 0)
            sum += i;
    }

    printf("Sum of odd numbers = %d", sum);

    return 0;
}