#include<stdio.h>
#include<stdlib.h>
#define N  5
int queue[N];
int rear=-1;
int front=-1;
int i;
void main()
{
    enqueue(2);
    enqueue(6);
    enqueue(3);
    enqueue(4);
    enqueue(5);
    display();
    dequeue();
    peek();
}
void enqueue(int x)
{
   if(rear==N-1)
   {
    printf("OVERFLOW/n");
   }
   else if(front==-1 && rear==-1)
   {
    front=rear=0;
    queue[rear]=x;

   }
   else
   {
    rear++;
    queue[rear]=x;
   }
}
void dequeue()
{
    if(rear==-1 && front==-1)
    {
        printf("UNDER FLOW/n");
    }
    else if(front==rear)
    {
        front =rear=-1;
    }
    else
    {
        printf("%d",queue[front]);
        front++;
    }
}
void display()
{
    if(front==-1 && rear==-1)
    {
        printf("EMPTY");
    }
    else
    {
        for(i=front;i<rear+1;i++)
        {
            printf("%d",queue[i]);
        }

    }
}
void peek()
{
    if(front==-1 && rear==-1)
    {
        printf("EMPTY");
    }
    else
    {
        printf("%d",queue[front]);
    }

}


    

   

   
