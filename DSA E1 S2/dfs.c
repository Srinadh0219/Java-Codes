#include<stdio.h>
#define max 4
void dfs(int adj[][max],int visited[],int start)
{
    int stack[max],i;
    int top=-1;
    printf("%d\t",start);
    visited[start]=1;
    stack[++top]=start;
    while(top!=-1)
    {
        start=stack[top];
        for(i=0;i<max;i++)
        {
            if(adj[start][i]==1 && visited[i]==0)
            {
                stack[++top]=i;
                printf("%d\t",i);
                visited[i]=1;
                break;
            }
        }
        if(i==max)
        top--;
    }
}
int main()
{
    int adj[max][max],i,j;
    int visited[max]={0};
    printf("enter the adj matrix:\n");
    for(i=0;i<max;i++)
    for(j=0;j<max;j++)
    scanf("%d",&adj[i][j]);
    dfs(adj,visited,0);
    return 0;

}