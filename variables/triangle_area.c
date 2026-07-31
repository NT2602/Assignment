#include <stdio.h>
#include <math.h>
int main()
{
    float a, b, c, s, area;

    printf("Enter the sides of the triangle: ");
    scanf("%f %f %f", &a, &b, &c);

    s = (a + b + c) / 2;
    area = sqrt(s * (s - a) * (s - b) * (s - c));

    printf("Semi-perimeter: %f\n", s);
    printf("Area of the triangle: %f\n", area);

    return 0;
}