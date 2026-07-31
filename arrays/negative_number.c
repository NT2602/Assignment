#include <stdio.h>

int main()
{
    int n, i, arr[100], count = 0;

    do
    {
        printf("Enter n: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);

    for (i = 0; i < n; i++)
        scanf("%d", &arr[i]);

    for (i = 0; i < n; i++)
    {
        if (arr[i] < 0)
        {
            count++;
        }
    }

    printf("Negative elements: %d", count);

    return 0;
}