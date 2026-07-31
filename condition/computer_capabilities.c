#include <stdio.h>

int main()
{
    char ch;

    printf("Enter a letter: ");
    scanf(" %c", &ch);

    switch (ch)
    {
    case 'B':
    case 'b':
        printf("Basic");
        break;

    case 'C':
    case 'c':
        printf("Cobol");
        break;

    case 'F':
    case 'f':
        printf("Fortran");
        break;

    case 'P':
    case 'p':
        printf("Pascal");
        break;

    case 'V':
    case 'v':
        printf("Visual C++");
        break;

    default:
        printf("No language available");
    }

    return 0;
}