#include <stdio.h>

void print_math(int a, int b) {
    printf("Sum: %d\n", a + b);
    printf("Product: %d\n", a * b);
}

int main(void) {
    int a, b;

    printf("Enter first number: ");
    if (scanf("%d", &a) != 1) {
        printf("Invalid input. Enter an integer.\n");
        return 1;
    }

    printf("Enter second number: ");
    if (scanf("%d", &b) != 1) {
        printf("Invalid input. Enter an integer.\n");
        return 1;
    }

    print_math(a, b);
    return 0;
}
