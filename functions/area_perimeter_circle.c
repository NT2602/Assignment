#include <stdio.h>
#define PI 3.14159

float inputRadius(float radius)
{
    printf("Enter the radius of cirlce: ");
    scanf("%f", &radius);
    return radius;
}

float area(float radius)
{
    return PI * radius * radius;
}

float perimeter(float radius)
{
    return 2 * PI * radius;
}

int main()
{
    float radius;
    radius = inputRadius(radius);
    printf("Area of circle: %.2f\n", area(radius));
    printf("Perimeter of circle: %.2f\n", perimeter(radius));
    return 0;
}
