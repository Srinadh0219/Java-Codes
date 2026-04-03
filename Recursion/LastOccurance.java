public class LastOccurance {
  public static int lastoccur(int ar[],int key,int i){
    if(i==ar.length){
      return -1;
    }
    int  isFound=lastoccur(ar,key,i+1);
    if(isFound==-1 && ar[i]==key){
      return i;
    }
    return isFound;
  }
  public static void main(String a[]){
    int ar[]={3,7,3,6,8,3,4};
    System.out.println(lastoccur(ar,3,0));
  }
}
