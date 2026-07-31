#include <stdio.h>

int main()
{
    int marks;
    char grade;

    printf("Enter marks: ");
    scanf("%d", &marks);
    if (marks >= 75)
        grade = 'A';
    else if (60 <= marks && marks < 75)
        grade = 'B';
    else if (45 <= marks && marks < 60)
        grade = 'C';
    else if (35 <= marks && marks < 45)
        grade = 'D';
    else
        grade = 'E';

    printf("Grade: %c\n", grade);
    return 0;
}