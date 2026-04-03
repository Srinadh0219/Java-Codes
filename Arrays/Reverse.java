public class Reverse {
public static void print(int a[]){
  int first=0;
  int last=a.length-1;

  while(first<last){
    int temp=a[last];
    a[last]=a[first];
    a[first]=temp;
    first++;
    last--;
  }
 
}
  public static void main(String[] args){
    int a[]={1,2,3,4};
  
    print(a);
    for(int i=0;i<=a.length-1;i++){
      System.out.println(a[i]);
    }
  }
}
