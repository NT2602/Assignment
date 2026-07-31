#include <stdio.h>

int main()
{
    int n, i, arr[100], allOdd = 1;

    do
    {
        printf("Enter n: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);

    for (i = 0; i < n; i++)
        scanf("%d", &arr[i]);

    for (i = 0; i < n; i++)
    {
        if (arr[i] % 2 == 0)
        {
            allOdd = 0;
            break;
        }
    }

    if (allOdd == 1)
        printf("All elements are odd");
    else
        printf("Not all elements are odd");

    return 0;
}