class Test2
{
  public static void main(String []ar)
	{
	  // int [][]x= {{1,2}, {3,4}, {5,6}};		 
	  // System.out.println(x[2][0]);-
	 int []x = {1,2,3};
	 int [][]y= new int [3][3];
	y[0][0]=5;
	y[0][1]=6;
	y[0][2]=7;
	
	y[1]=x;
	y[2]= new int[] {9,8,7};


	for(int i= 0 ; i< 3 ; i++)
	{
                	for (int j= 0 ; j< 3 ; j++)
	  {
		System.out.print(y[i][j] + "\t");
	  }
		System.out.print("\n");		
	}



	}
}