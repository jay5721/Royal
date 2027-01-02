#include <stdio.h>
#include <stdlib.h>

// self ref. structure

struct node
{
    int data;
    struct node *next;
} *head = NULL, *last = NULL;

void addNode(int num)
{
    struct node *tmp;
    if (head == NULL)
    {
        tmp = (struct node *)malloc(sizeof(struct node));
        tmp->data = num;
        tmp->next = NULL;
        head = tmp;
        last = tmp;
    }
    else
    {

        tmp = (struct node *)malloc(sizeof(struct node));
        tmp->data = num;
        tmp->next = NULL;
        last->next = tmp;
        last = tmp;
    }
}

void display()
{
    struct node *p = head;
    while (p != NULL)
    {
        printf(" %d ", p->data);
        p = p->next;
    }
}

int main()
{

    addNode(10);
    addNode(20);
    addNode(30);
    addNode(40);
    addNode(50);

    display();

    return 0;
}