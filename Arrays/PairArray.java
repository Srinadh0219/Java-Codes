import java.util.*;
public class PairArray {
  public static void Print(int numbers[]){
    for(int i=0;i<numbers.length-1;i++){
      for(int j=i+1;j<numbers.length;j++){
        System.out.println(numbers[i]+","+numbers[j]);
      }
    }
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
