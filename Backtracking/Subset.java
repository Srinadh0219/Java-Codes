public class Subset {
   public static void findSubset(String str,int i,String ans){
    if(i==str.length()){
      if(ans.length()==0){
        System.out.println("Null");
      }
      else{
      System.out.println(ans);
      }
      return;
    }
     // BackTrack when it reach i==3
    findSubset(str,i+1,ans+str.charAt(i)); // Yes
    findSubset(str,i+1,ans); // No     
   }

  public static void main(String args[]){
    String str="abc";
    String ans=" ";
    findSubset(str,0,ans);
  }
}
