#include <stdio.h>

int main() {
    int num1, num2, product;

    printf("Enter number 1: ");
    scanf("%d", &num1);

    printf("Enter number 2: ");
    scanf("%d", &num2);

    product = num1 * num2;

    if( product > 100) {
        printf("The product of thetwo numbers is greater than 100.\n");
    } else {
        printf("The product of the two numbers is not greater than 100.\n");
    }
    return 0;
}