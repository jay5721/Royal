#include<stdio.h>
#include<stdlib.h>

struct node{
    int data;
    struct node *next;
};

struct node *head = NULL, *last = NULL;

int main(){
        struct node *temp=(struct node*)malloc(sizeof(struct node));
        temp->data=10;
        temp->next=NULL;
        head=temp;
        last=temp;

        temp=(struct node*)malloc(sizeof(struct node));
        temp->data=20;
        temp->next=NULL;
        last->next=temp;
        last=temp;
    
        temp=(struct node*)malloc(sizeof(struct node));
        temp->data=30;
        temp->next=NULL;
        last->next=temp;
        last=temp;    

        return 0;
}