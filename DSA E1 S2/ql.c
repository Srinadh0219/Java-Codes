#include<stdio.h>
#include<stdlib.h>
struct node
{
int data;
struct node *next;
};
struct node *rear=0;
struct node *front=0;

void main()
{
enqueue(2);
dequeue();
enqueue(4);
enqueue(6);
display();
}




void enqueue(int x)
{
struct node *newnode;
newnode=(struct node*)malloc(sizeof(struct node));
newnode->data=x;
newnode->next=0;

if(front==0 && rear==0)
{
front=rear=newnode;
}
else
{
rear->next=newnode;
rear=newnode;
}
}

void dequeue()
{
struct node *temp;
temp=front;
if(front==0  )
{
printf("queue is empty");
}
else
{
front=front->next;
free(temp);
}
}

void display()
{
if(front==0 && rear==0)
{
printf("queue is empty");
}
else
{
printf("%d",front->data);
front=front->next;
}
}

