#include <stdio.h>

int main()
{
    int arr[100], n, i;

    do {
        printf("Enter n: ");
        scanf("%d", &n);
    } while (n <= 0 || n > 100);
 
    for (i = 0; i < n; i++){
        scanf("%d", &arr[i]);
    }

    for (i = 0; i < n; i++)
        if (arr[i] % 3 == 0 || arr[i] % 5 == 0){
            printf("%d ", arr[i]);
        }

    return 0;
}