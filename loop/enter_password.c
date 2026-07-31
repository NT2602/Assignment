#include <stdio.h>

int main()
{
    int password, attempts = 1;

    for (attempts; attempts <= 3; attempts++)
    {
        printf("Enter password: ");
        scanf("%d", &password);

        if (password == 12345)
        {
            printf("Correct password");
            break;
        }
        else
        {
            printf("Invalid password\n");
        }
        if (attempts == 3)
            printf("Exceeds 3 incorrect attempts.");
    }

    return 0;
}