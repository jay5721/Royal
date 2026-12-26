#include<stdio.h>
#define SIZE 5

int arr[] = {50, 40, 30, 20, 10};

void display()
{
    int i;

    printf("\nElements in the Array : ");

    for(i = 0; i < SIZE; i++)
    {
        printf("%d ", arr[i]);
    }
}

void bubbleSort()
{
    int i, j, tmp;

    for(i = 0; i < SIZE - 1; i++)
    {
        for(j = 0; j < SIZE - i - 1; j++)
        {
            if(arr[j] > arr[j + 1])
            {
                tmp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = tmp;
            }
        }
    }
}

int main()
{
    display();
    bubbleSort();
    display();

    return 0;
}