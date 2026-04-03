#include<stdio.h>
#include<stdlib.h>
void dequeue();
void enqueue();
void display();
struct node
{
   int data;
   struct node *next; 
}*temp,*rear,*front,*new;
void main()
{
    printf("\n 1-enqueue 2-dequeue 3-diaplay 4-exit");
    int choice;
    while(1)
    {
        printf("enter the choice");
        scanf("%d",&choice);
        switch(choice)
        {
            case 1:enqueue();
            break;
            case 2:dequeue();
            break;
            case 3:display();
            break;
            case 4:exit(0);
            default:printf("invalid");
        }
    }
}
void enqueue()
{
    new=(struct node*)malloc(sizeof(struct node));
    printf("enter the data");
    scanf("%d",&new->data);
    if(rear==NULL && front==NULL)
    {
        front=rear=new;
    }
    else{
        rear->next=new;
        rear=new;
    }

}
void dequeue()
{
    front=temp;
    
    if(rear==NULL && front==NULL)
    {
        printf("queue is empty");
    }
    else if(rear==front)
    {
        rear=front=NULL;

    }
    else{
      front=front->next;
      free(temp);
    }
}
void display()
{
    temp=front;
    if(front==NULL && rear==NULL)
    {
        printf("queue is empty");
    }
    else{
        while(temp!=NULL)
        {
            printf("%d",temp->data);
            temp=temp->next;
        }
    }
}
    
        

    
