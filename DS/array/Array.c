#if defined(__has_include)
#if __has_include(<stdio.h>)
#include <stdio.h>
#else
int printf(const char *format, ...);
#endif
#else
#include <stdio.h>
#endif

#define SIZE 5

int arr[SIZE];

void insertData(int location, int data)
{
    int i;

    if (location < 1 || location > SIZE)
    {
        printf("\nInvalid location: %d", location);
        return;
    }

    for (i = SIZE - 1; i >= location; i--)
    {
        arr[i] = arr[i - 1];
    }
    arr[location - 1] = data;
}

void display()
{
    int i;
    printf("\nElements in the array : \n");
    for (i = 0; i < SIZE; i++)
    {
        printf(" %d ", arr[i]);
    }
}

void deleteData(int location)
{
    int i;

    if (location < 1 || location > SIZE)
    {
        printf("\nInvalid location: %d", location);
        return;
    }

    for (i = location - 1; i < SIZE - 1; i++)
    {
        arr[i] = arr[i + 1];
    }
    arr[SIZE - 1] = 0;
}

void linearSearch(int key)
{
    // 10 20 30 40 50
    // key = 40
    // key = 400
    int i;
    int found = 0; // not found
    for (i = 0; i < SIZE; i++)
    {
        if (arr[i] == key)
        {
            found = 1;
        }
    }

    if (found == 0)
    {
        printf("\n%d not found ", key);
    }
    else
    {
        printf("\n%d  found ", key);
    }
}

int main()
{

    insertData(1, 10);
    insertData(2, 20);
    display(); // 10 20 0 0 0

    insertData(1, 30);
    display(); // 30 10 20 0 0

    insertData(3, 40);
    display(); // 30 10 40 20  0

    deleteData(4);
    display(); // 30 10 40 0 0

    deleteData(1);
    display(); //  10 40  0 0 0

    linearSearch(40); 
    linearSearch(400); 
    

    return 0;
}