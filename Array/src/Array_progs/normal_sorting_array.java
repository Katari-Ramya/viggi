package Array_progs;

public class normal_sorting_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {5,9,1,12,7,6,17,96};
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		for(int i:a)
		{
			System.out.print(i+" ");
		}

	}

}
