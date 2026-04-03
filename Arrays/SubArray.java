import java.util.Scanner;
// maximum sub array
public class SubArray {
    public static void Print(int numbers[]){
      int max=Integer.MIN_VALUE;
      int curr; 
    for(int i=0;i<numbers.length;i++){
      int start=i;
  
      for(int j=i;j<numbers.length;j++){
        int end =j;
        curr=0;
        for(int k=start;k<=end;k++ )
        {
          System.out.print(numbers[k]);
          curr+=numbers[k]; 
        }
        System.out.println();
        if(max<curr){
          max=curr;
        }
    
      }
    }
    System.out.println("Maximum array"+max);
  }
  public static void main(String args[]){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter array size");
    int n =sc.nextInt();
    int numbers[] = new int[n];
    System.out.println("Enter Array elements");
    for(int i=0;i<n;i++){
     numbers[i]=sc.nextInt();
    }
   Print(numbers);
  }
}
