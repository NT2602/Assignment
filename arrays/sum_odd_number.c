#include <stdio.h>

int main()
{
    int arr[100], n, i, sum = 0;

    do
    {
        printf("Enter n: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);

    for (i = 0; i < n; i++)
    {
        scanf("%d", &arr[i]);
    }

    for (i = 0; i < n; i++)
    {
        if (arr[i] % 2 != 0)
            sum += arr[i];
    }

    printf("Sum of odd elements = %d", sum);

    return 0;
}