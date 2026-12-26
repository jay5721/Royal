#include <stdio.h>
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
    int j, tmp, i, min;

    for(i = 0; i < SIZE - 1; i++)
    {
        min = i;

        for(j = i + 1; j < SIZE; j++)
        {
            if(arr[j] < arr[min])
            {
                min = j;
            }
        }

        tmp = arr[i];
        arr[i] = arr[min];
        arr[min] = tmp;
    }
}

int main()
{
    display();
    selectionSort();
    display();

    return 0;
}