#include<stdio.h>
#include<stdlib.h> 



int main(){


    int *a;
    int *arr;//0
    int i;

    a  = (int*)malloc(sizeof(int));//4
    arr = (int*) calloc(5,sizeof(int)); 

    printf("Enter num");
    scanf("%d",a);
    printf(" a = %d",*a);
    
    for(i=0;i<5;i++){
        printf("Enter value");
        scanf("%d",&arr[i]);
    }
    
    for(i=0;i<5;i++){
        printf(" %d", arr[i]);
    }
    

    free(a);
 

    return 0;
}