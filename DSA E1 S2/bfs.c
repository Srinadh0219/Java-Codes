#include<stdio.h>
#define max 2
void bfs(int adj[][max],int visited[],int start)
{
int queue[max];
int front=-1,rear=-1,i;
queue[++rear]=start;
visited[start]=1;
while (front!=rear)
{
    start=queue[++front];
    printf("%d\t",start);
    for(i=0;i<max;i++)
    {
        if(adj[start][i]==1 && visited[i]==0)
        {
            queue[++rear]=i;
            visited[i]=1;
        }
    }
}
}
int main()
{
    int adj[max][max],i,j;
    int visited[max]={0};
    printf("enter the adj matrix");
    for(i=0;i<max;i++)
    for(j=0;j<max;j++)
    scanf("%d",&adj[i][j]);
    bfs(adj,visited,0);
    return 0;
}
