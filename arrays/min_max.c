#include <stdio.h>

int main()
{
    int arr[100], n, i, min, max;

    do
    {
        printf("Enter number of elements: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);

    for (i = 0; i < n; i++)
    {
        scanf("%d", &arr[i]);
    }

    min = max = arr[0];

    for (i = 1; i < n; i++)
    {
        if (arr[i] < min)
            min = arr[i];
        if (arr[i] > max)
            max = arr[i];
    }

    printf("Minimum = %d\nMaximum = %d", min, max);

    return 0;
}