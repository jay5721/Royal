#include<stdio.h>
#define SIZE 5

//int arr[] = {50, -40, 130, 17, 10};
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

void selectionSort()
{
    int i, j, minIndex, tmp;

    for(i = 0; i < SIZE - 1; i++)
    {
        minIndex = i;

        for(j = i + 1; j < SIZE; j++)
        {
            if(arr[j] < arr[minIndex])
            {
                minIndex = j;
            }
        }

        if(minIndex != i)
        {
            tmp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = tmp;
        }
    }
}

int main()
{
    display();
    selectionSort();
    display();

    return 0;
}