#include<stdio.h>
#define SIZE 5 

int arr[SIZE];


void insertData(int location,int data){
    int index = location - 1; 
    int i;
    for(i=SIZE-1; i>index  ; i--){
        arr[i] = arr[i-1];
    }
    //
    arr[index] = data; 
}

void display(){
    int i;
    printf("\nElements in the Array : \n");
    for(i=0;i<SIZE;i++){
        printf(" %d",arr[i]);
    }
}

void deleteData(int location){
    int index = location -1 ;
    int i;
    for(i=index;i<SIZE-1;i++){
        arr[i] = arr[i+1];
    }
    arr[SIZE-1] = 0; 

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
            break; 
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


int main(){

    insertData(1,10);
    insertData(2,20);
    insertData(3,30);
    display(); //10 20 30 0 0 
    insertData(1,40);//40 10 20 30 0 
    insertData(2,100); 
    display();//   //40 100 10 20 30
 
    deleteData(1);//100 10 20 30 0 
    deleteData(3); //100 10  30 0 0 
    display();//100 10 30 0 0 
    linearSearch(30); //found 
    linearSearch(300); //not found 
    
    return 0;
}