public class Compare{
  public static void main(String args[])
  {
    String name="Srinadh";
    String name2="Srinadh";
    String name3=new String("Srinadh"); // name and name 2 points to Srinadh but new keyword create new Srinadh so will not point to name and name2
    // we use equals 
    if(name==name2){
      System.out.println("MAtched");
    }
    else{
      System.out.println("Not matches");
    }

    if(name==name3){
      System.out.println("MAtched");
    }
    else{
      System.out.println("Not matches");
    }
    if(name.equals(name3)){
      System.out.println("MAtched");
    }
    else{
      System.out.println("Not matches");
    }
  }
}