#include <stdio.h>

// Function declarations
void inputMark(float *db, float *c, float *oop, float *java);
float calculateGPA(float db, float c, float oop, float java);
void displayGPA(float gpa);
void displayRank(float gpa);

int main()
{
    int choice;
    float database = -1, c = -1, oop = -1, java = -1;
    float gpa = 0;

    do
    {
        printf("\n===== MENU =====\n");
        printf("1. Input mark\n");
        printf("2. Display GPA\n");
        printf("3. Display Rank\n");
        printf("4. Quit\n");
        printf("Choose: ");
        scanf("%d", &choice);

        switch (choice)
        {
        case 1:
            inputMark(&database, &c, &oop, &java);
            gpa = calculateGPA(database, c, oop, java);
            break;

        case 2:
            if (database == -1)
                printf("Please input marks first!\n");
            else
                displayGPA(gpa);
            break;

        case 3:
            if (database == -1)
                printf("Please input marks first!\n");
            else
                displayRank(gpa);
            break;

        case 4:
            printf("Goodbye!\n");
            break;

        default:
            printf("Invalid choice!\n");
        }

    } while (choice != 4);

    return 0;
}

// Function to input marks
void inputMark(float *db, float *c, float *oop, float *java)
{
    do
    {
        printf("Enter Database mark (0-10): ");
        scanf("%f", db);
    } while (*db < 0 || *db > 10);

    do
    {
        printf("Enter C mark (0-10): ");
        scanf("%f", c);
    } while (*c < 0 || *c > 10);

    do
    {
        printf("Enter OOP mark (0-10): ");
        scanf("%f", oop);
    } while (*oop < 0 || *oop > 10);

    do
    {
        printf("Enter Java mark (0-10): ");
        scanf("%f", java);
    } while (*java < 0 || *java > 10);
}

// Function to calculate GPA
float calculateGPA(float db, float c, float oop, float java)
{
    float avg10 = (db + c + oop + java) / 4;
    return (avg10 / 10) * 4;
}

// Function to display GPA
void displayGPA(float gpa)
{
    printf("GPA = %.2f\n", gpa);
}

// Function to display rank
void displayRank(float gpa)
{
    if (gpa >= 3.60)
        printf("Rank: Excellent\n");
    else if (gpa >= 3.20)
        printf("Rank: Good\n");
    else if (gpa >= 2.50)
        printf("Rank: Fair\n");
    else if (gpa >= 2.00)
        printf("Rank: Average\n");
    else
        printf("Rank: Weak\n");
}