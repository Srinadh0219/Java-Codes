#include<stdio.h>
int main()
{
  	 int n;
  printf("arrey size");
  scanf("%d",&n);
 	 int a[n];
 	int i;
 printf("enter the arrey");
       for(i=0;i<n;i++)
         {
           scanf("%d",&a[i]);
        }
  quicksort(a,0,n-1);
  printf("sorted arrey is");
     for(i=0;i<n;i++)
       {
          printf("%d",a[i]);
          printf("\n");
      }
   return 0;
}


quicksort(int a[],int low,int high)
    {
      int i,j,pivot,t;
            if(low<high)
		{
			i=low;
			j=high;
			pivot=low;
while(i<j)
	{
		while(a[i]<=a[pivot])
			{
				i++;
			}
		while(a[j]>a[pivot])
			{
				j--;
			}
	if(i<j)
	{
		t=a[i];
		a[i]=a[j];
		a[j]=t;
	}
	else
	{
		t=a[j];
		a[j]=a[pivot];
		a[pivot]=t;
	}



quicksort(a,low,j-1);
quicksort(a,j+1,high);
}
}
}



    

    


