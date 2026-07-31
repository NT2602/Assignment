#include <stdio.h>

int main()
{
    int arr[100], n, i, j, prime;

    do
    {
        printf("Enter n: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);

    for (i = 0; i < n; i++)
        scanf("%d", &arr[i]);

    printf("Prime numbers: ");

    for (i = 0; i < n; i++)
    {
        if (arr[i] < 2)
            continue;

        prime = 1;

        for (j = 2; j < arr[i]; j++)
        {
            if (arr[i] % j == 0)
            {
                prime = 0;
                break;
            }
        }

        if (prime == 1)
            printf("%d ", arr[i]);
    }

    return 0;
}