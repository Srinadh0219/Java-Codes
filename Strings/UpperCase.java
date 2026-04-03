public class UpperCase {
  public static String toUpperCase(String name){
  StringBuilder sb =new StringBuilder("");
  char ch=Character.toUpperCase(name.charAt(0));
  sb.append(ch);

  for(int i=1;i<name.length();i++){
    if(name.charAt(i)==' ' && i<name.length()-1){
      sb.append(name.charAt(i));
      i++;
      sb.append(Character.toUpperCase(name.charAt(i)));
    }
    else{
      sb.append(name.charAt(i));
    }
  }
return sb.toString();
  }


  
  public static void main(String args[]){
    String name="hi this is srinadh";
     System.out.println(toUpperCase(name));
  }
}
