public class SpiralMatrix{



  public static void printSpiral(int mat[][]){
    int StartRow=0;
    int StartCol=0;
    int endRow=mat.length-1;
    int endCol=mat[0].length-1;
while(StartRow<= endRow && StartCol <=endCol){

// top
for(int j=StartCol;j<=endCol;j++){

System.out.print(mat[StartRow][j] +" "  ) ;
}
 // right
 for(int i=StartRow+1; i<=endRow; i++) {
 System.out.print(mat[i][endCol]+" ");
 } 
   // bottom
   for(int j=endCol-1;j>=StartCol;j--){
   if(StartRow == endRow){
      break;
   }
    System.out.print(mat[endRow][j]+" ");
   }

   // left
   for(int i=endRow-1;i>=StartRow+1;i--){
      if(StartCol == endCol){
      break;
   }
   System.out.print(mat[i][StartCol]+" ");
   }
   
   
   
   StartCol++;
   StartRow++;
   endCol--;
   endRow--;
   } 
   System.out.println();
  }




  public static void main(String args[]){
    int mat[][] = {{1,2,3,4},
                      {5,6,7,8},
                    {9,10,11,12},
                  {13,14,15,16}};
                    printSpiral(mat);
  }

}    
