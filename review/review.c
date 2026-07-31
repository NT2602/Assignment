#include <stdio.h>

#define MAX 100

void inputArray(int a[], int *n);
void outputArray(int a[], int n);
void sortDescending(int a[], int n);
int checkAllOdd(int a[], int n);
void searchValue(int a[], int n);
int isPrime(int x);
void displayPrime(int a[], int n);
int quitProgram();

int main()
{
    int a[MAX];
    int n = 0;
    int choice;

    do
    {
        printf("\n========= MENU =========\n");
        printf("1. Input the array\n");
        printf("2. Output the array\n");
        printf("3. Print array in descending order\n");
        printf("4. Check if all elements are odd\n");
        printf("5. Search a value\n");
        printf("6. Display prime numbers in array\n");
        printf("7. Quit\n");
        printf("Choose: ");
        scanf("%d", &choice);

        switch (choice)
        {
        case 1:
            inputArray(a, &n);
            break;

        case 2:
            outputArray(a, n);
            break;

        case 3:
            sortDescending(a, n);
            outputArray(a, n);
            break;

        case 4:
            if (checkAllOdd(a, n))
                printf("All elements are odd numbers.\n");
            else
                printf("Not all elements are odd numbers.\n");
            break;

        case 5:
            searchValue(a, n);
            break;

        case 6:
            displayPrime(a, n);
            break;

        case 7:
            if (quitProgram())
                choice = 7;
            else
                choice = 0;
            break;

        default:
            printf("Invalid choice!\n");
        }

    } while (choice != 7);

    return 0;
}

// 1. Input array
void inputArray(int a[], int *n)
{
    do
    {
        printf("Enter number of elements (1-100): ");
        scanf("%d", n);
    } while (*n < 1 || *n > 100);

    for (int i = 0; i < *n; i++)
    {
        printf("a[%d] = ", i);
        scanf("%d", &a[i]);
    }
}

// 2. Output array
void outputArray(int a[], int n)
{
    if (n == 0)
    {
        printf("Array is empty!\n");
        return;
    }

    printf("Array: ");
    for (int i = 0; i < n; i++)
    {
        printf("%d ", a[i]);
    }
    printf("\n");
}

// 3. Sort descending
void sortDescending(int a[], int n)
{
    int temp;

    for (int i = 0; i < n - 1; i++)
    {
        for (int j = i + 1; j < n; j++)
        {
            if (a[i] < a[j])
            {
                temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
    }
}

// 4. Check all odd
int checkAllOdd(int a[], int n)
{
    for (int i = 0; i < n; i++)
    {
        if (a[i] % 2 == 0)
            return 0;
    }
    return 1;
}

// 5. Search value
void searchValue(int a[], int n)
{
    int x, count = 0;

    printf("Enter value to search: ");
    scanf("%d", &x);

    for (int i = 0; i < n; i++)
    {
        if (a[i] == x)
            count++;
    }

    printf("%d appears %d time(s) in the array.\n", x, count);
}

// Check prime number
int isPrime(int x)
{
    if (x < 2)
        return 0;

    for (int i = 2; i <= x / 2; i++)
    {
        if (x % i == 0)
            return 0;
    }

    return 1;
}

// 6. Display prime numbers
void displayPrime(int a[], int n)
{
    int found = 0;

    printf("Prime numbers: ");
    for (int i = 0; i < n; i++)
    {
        if (isPrime(a[i]))
        {
            printf("%d ", a[i]);
            found = 1;
        }
    }

    if (!found)
        printf("None");

    printf("\n");
}

// 7. Quit
int quitProgram()
{
    int confirm;
    printf("Are you sure? Enter 1 to exit: ");
    scanf("%d", &confirm);

    if (confirm == 1)
        return 1;
    else
        return 0;
}