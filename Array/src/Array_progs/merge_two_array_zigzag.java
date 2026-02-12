package Array_progs;

public class merge_two_array_zigzag {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4,5};
		int [] b= {6,7,8,9,10,11,12};
		int i=0,j=0;
		int c []=new int[a.length+b.length];
		for(int k=0;k<c.length;k++)
		{
			if(i<a.length)
			{
				c[k]=a[i];
				i++;
				k++;
			}
			if(j<b.length)
			{
				c[k]=a[j];
				j++;
			}
			System.out.print(c[k]+" ");
		}


	}

}
