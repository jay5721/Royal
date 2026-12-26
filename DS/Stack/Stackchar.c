#include <stdio.h>
#define SIZE 50

char stack[SIZE];
int top = -1;

void push(char num)
{
    if (top == SIZE - 1)
    {
        printf("\nStack Overflow : %c", num);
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
        printf("\n%c pop", stack[top]);
        top--;
    }
}

void display()
{
    int i;
    printf("\nStack Data: ");
    for (i = top; i >= 0; i--)
    {
        printf("%c", stack[i]);
    }
}

void peek(){
    if(top == -1){
        printf("\nStack empty");
    }else{
        printf("\n%c ",stack[top]); 
    }
}

void peep(int location){
    int index = top - location + 1; 
    printf("\n%c ",stack[index]); 
}

int main()
{
    char str[30]; //royal 
    int i; 
    printf("Enter the string");
    scanf("%s",&str);
         
    //r o y a l \0
    //0 1 2 3 4 5 

    for(i=0;str[i]!='\0';i++){
        push(str[i]); //0th index 
    }

    display();


    return 0;
}