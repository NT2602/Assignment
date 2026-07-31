#include <stdio.h>

int main()
{
    int n, i, arr[100], x, count = 0;

    do
    {
        printf("Enter n: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);

    for (i = 0; i < n; i++)
    {
        scanf("%d", &arr[i]);
    }

    printf("Enter x: ");
    scanf("%d", &x);

    for (i = 0; i < n; i++)
    {
        if (arr[i] == x)
            count++;
    }

    printf("%d appears %d times", x, count);

    return 0;
}