#if __has_include(<stdio.h>)
#include <stdio.h>
#else
int printf(const char *format, ...);
#endif
#define SIZE 5

int stack[SIZE];
int top = -1;

void push(int num)
{
    if (top == SIZE - 1)
    {
        printf("\nStack Overflow : %d", num);
    }
    else
    {
        top++;
        stack[top] = num;
    }
}

void pop()
{
    if (top == -1)
    {
        printf("\nStack Underflow");
    }
    else
    {
        printf("\n%d pop", stack[top]);
        top--;
    }
}

void display()
{
    int i;
    printf("\nStack Data: ");
    for (i = top; i >= 0; i--)
    {
        printf("\n%d", stack[i]);
    }
}

int main()
{

    push(10);
    push(20);
    push(30);
    display(); // 30 20 10
    push(40);
    push(50);
    push(60);  // overflow
    display(); // 50 40 30 20 10
    pop();
    pop();
    display(); // 30 20 10
    


    return 0;
}