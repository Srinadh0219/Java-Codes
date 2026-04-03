public class joggedArray{
    public static void main(String a[])
    {
        int nums[][] = new int[3][]; // jogged array means row size is constant but column size is varying 
        nums[0]=new int[2]; // the columns size of first row is 2
        nums[1]=new int[4];   // Second row column size is 4
        nums[2]=new int[3];//  column size 3

        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<nums[i].length;j++)
            {
                nums[i][j]=(int)(Math.random()*10);
            }
        }


        for(int n[] : nums)  // Enhanced for loop
        {
            for(int m :n)
            {
                System.out.print(m + " ");
            }
            System.out.println();
        }
    }

}
