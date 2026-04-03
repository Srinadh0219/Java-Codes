import java.util.*;

public class SubString {
 
  public static void main(String args[]){
    ArrayList<String> arr = new ArrayList<>();
    String list ="Ramesh";
  
    int n=list.length();
    for(int i=0;i<n;i++){
      for(int j=i;j<n;j++){
        String temp=list.substring(i, j+1);
        arr.add(temp);
      }
    }
    System.err.println(arr);
  }
}
