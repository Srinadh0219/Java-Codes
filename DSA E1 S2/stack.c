#include<stdio.h>
char stack[100],ele;
int top=-1,size=10,max=9,min=-1;
void push(char ele)
{
		 if(top==max)
		 printf("stack overflow");
  		 else
                   {
			 top++;
			 stack[top]=ele;
			 printf("\n%c inserted successfully",ele);
                   }
 }
 
 char pop()
 {
    if(top==min)
     {
	  printf("stack underflow");
	  return(NULL);
     }
  else
      {
	  ele=stack[top];
	  top--;
	  printf("\n%c is popped\n",ele);
	  return(ele);
      }
  }
  
  void display()
  {
	  int i;
	  printf("\n stack elements are \n");
	  for(i=0;i<=top ;top++)
	  printf("%c\n",stack[i]);
  }
  
  int priority(char op)
  {
	  if(op=='+' || op=='-')
	   return(2);
	   else
	   return(1);
   }
   
   void main()
   {
        char infix[]="a+b*c+d";
        int i,pos=0;
        char postfix[100];
        for(i=0;infix[i]!='\0';i++)
        {
           if(infix[i]=='+' || infix[i]=='-'|| infix[i]=='*' || infix[i]=='/')
           {
              while((priority(infix[i])>=priority(stack[top]))&&(top>min))
                 {
		         ele=pop();
		         postfix[pos]=ele;
		         pos++;
                 }
           }
            else
              {
		   postfix[pos]=infix[i];
		   pos++;
              }
      }
      while(top>min)
        {
	      ele=pop();
	      postfix[pos]=ele;
	      pos++;
        }
      printf("\n postfix expression is %s\n",postfix);
     }
    for(i=0;postfix[i]!='\0';i++)
    {
     if(postfix[i]=='+' || postfix[i]=='-' || postfix[i]=='*' || postfix[i]=='/'); 
     {
     val 1=pop();
     val 2=pop();
     switch(prefix[i])
     {
     case'+':push(val 1+ val 2);
                     break;
      case'-':push(val 1 - val 2);
      
     
        
  
  
