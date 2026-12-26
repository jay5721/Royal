#include <stdio.h>
#define SIZE1 5
#define SIZE2 5
#define SIZE 10

int arr1[] = {10, 20, 50, 95, 100};
int arr2[] = {20, 50, 60, 70, 90};
int arr3[10];

void display()
{
    int i;
    printf("\nElements in the Array : ");
    for (i = 0; i < SIZE; i++)
    {
        printf(" %d ", arr3[i]);
    }
}

void mergeSort()
{
    int i = 0;
    int j = 0;
    int k = 0;

    while (i < SIZE1 && j < SIZE2)
    {
        if (arr1[i] <= arr2[j])
        {
            arr3[k] = arr1[i];
            i++;
            k++;
        }
        else
        {
            arr3[k] = arr2[j];
            j++;
            k++;
        }
    }

    while (i < SIZE1)
    {
        arr3[k++] = arr1[i++];
    }
    while (j < SIZE2)
    {
        arr3[k++] = arr2[j++];
    }
}

int main()
{

    mergeSort();
    display();
    return 0;
}