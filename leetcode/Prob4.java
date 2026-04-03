// test Case:[1,1,1,6,1,1,]  o/p:3 
// test Case : [1,2,1,3,1]  o/p : 3  3-index=3 and 1-index=0 so 3-0=3

public class Prob4 {
  public static void main(String args[]){
   int colors[]={1,2,1,3,1};
   int n=colors.length;
   int max=-1;
   for(int i=0;i<n;i++){
  if(colors[i]!=colors[n-1]){
max=Math.max(max,n-1-i);
break;
  }

}
for(int i=n-1;i<0;i--){
  if(colors[0]!=colors[i]){
    max=Math.max(max,i);
  }
}
 

  System.out.println(max);
}
}
