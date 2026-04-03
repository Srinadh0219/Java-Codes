// Largest , smallest,Linear Search
public class LargestElement {
  public static void Largest(int a[]){
   int b=a[0];
    for(int i=0;i<a.length;i++){
    
      if(a[i]>b){
       b=a[i];
      }
    }
    System.out.println(b);
  }

  public static void main(String args[]){
    int a[] = {2,5,4,1};
    Largest(a);

  }
}
