#include <stdio.h>

int main()
{
    int n, num1 = 0, num2 = 1, next, i;

    printf("Enter number: ");
    scanf("%d", &n);

    for (i = 0; i <= n; i++)
    {
        printf("%d ", num1);

        next = num1 + num2;
        num1 = num2;
        num2 = next;
    }

    return 0;
}