#include <stdio.h>

int main()
{
    int n, num1 = 1, num2 = 1, next, i;

    printf("Enter number: ");
    scanf("%d", &n);

    printf("%d %d ", num1, num2);

    for (i = 3; i <= n; i++)
    {
        next = num1 + num2;
        printf("%d ", next);
        num1 = num2;
        num2 = next;
    }

    return 0;
}