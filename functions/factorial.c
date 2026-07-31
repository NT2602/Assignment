#include <stdio.h>

int inputNumber(int n)
{
    printf("Enter a number: ");
    scanf("%d", &n);
    return n;
}

int factorial(int n)
{
    int factorial = 1;
    if (n < 0)
    {
        printf("Factorial is not defined for negative numbers.\n");
        return -1;
    }
    else
    {
        for (int i = 1; i <= n; i++)
        {
            factorial *= i;
        }
    }
    return factorial;
}

int main()
{
    int n;
    n = inputNumber(n);
    int result = factorial(n);
    if (result != -1)
    {
        printf("Factorial of %d: %d\n", n, result);
    }
    return 0;
}