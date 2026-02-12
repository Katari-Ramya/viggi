package two_D_array;

public class upper_triangle_matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{1,2,3},{0,5,6},{0,0,9}};
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				if(j>=i)
				{
					System.out.print(a[i][j]+" ");
				}
				else
				{
					System.out.print(0+" ");
				}
			}
			System.out.println();
		}


	}

}
