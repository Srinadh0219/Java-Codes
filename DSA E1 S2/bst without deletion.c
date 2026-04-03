#include<stdio.h>
#include<stdlib.h>

    struct node
    {
     int data;
     struct node *left;
     struct node *right;
     
   
     }*root;
     struct node *temp;
     struct node *create(int x)
     {
     temp=(struct node*)malloc(sizeof (struct node));
     temp->data=x;
     temp->left=NULL;
     temp->right=NULL;
     return(temp);
     }
     
     struct node *insert(struct node *root,int x)
     {
     if(root==NULL)
     root=create(x);
     else if(x <= root->data)
      root->left=insert(root->left,x);
      else if(x> root->data)
      root->right=insert(root->right,x);
      return root;
      }
      
      struct node *search(struct node *root,int x)
      {
      if(root==NULL)
      {
      return (NULL);
      }
      else
      {
      if(root->data==x)
      {
      return root;
      }
      
      else if(x<root->data)
      {
      return (search(root->left,x));
      }
      else if(x>root->data)
      {
      return(search(root->right,x));
      
      
      }
      }
      }
      int main()
{
int ele,n,i;
  printf("enter no of elements to be inserted\n");
  scanf("%d",&n);
  if(n>0)
  {
    printf("enter elements\n");
    scanf("%d",&ele);
    root=insert(root,ele);
 	 for(i=1;i<n;i++)
  		{
  			printf("enter elements\n");
  			scanf("%d",&ele);
 			 insert(root,ele);
  		}
  }
  printf("enter elemet to be searched\n");
  scanf("%d",&ele);
  if(search(root,ele)==NULL)
  printf("element not found\n");
  else
  printf("element found\n");
  
      }
     
     
     
     
     
     
     
     
     
     
    
	


