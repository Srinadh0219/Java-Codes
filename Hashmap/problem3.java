// The Highest frequency number in a an array
// TestCase : a[1,2,1,2,5,2,]  o/p: 2


import java.util.*;
public class problem3 {
  public static void main(String a[]){
    HashMap <Integer , Integer> map=new HashMap<>();
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter the Size of array");
    int n=sc.nextInt();

      int arr[]=new int[n];

      System.out.println("Enter the array elements");
    for(int i=0;i<n;i++){
      arr[i]=sc.nextInt();
    }


    for(int i=0;i<n;i++){
     int s=arr[i];
     map.put(s,map.getOrDefault(s,0)+1);  // if element not there in map it give 1 or else it give +1
    }

    for(int sri:map.keySet()){
      int val =map.get(sri);
      if(val>n/2){
        System.out.println("the Highest Frequency number is "+ sri);
      }
    }
    }
   

  }

