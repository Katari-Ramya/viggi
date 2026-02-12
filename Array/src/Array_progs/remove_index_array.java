package Array_progs;

public class remove_index_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {10,90,76,54,7};
		int index=2;
		int b[] = new int[a.length-1];
		int j=0;
		for(int i=0;i<a.length;i++)
		{
			if(i!=index)
			{
				b[j]=a[i];
				j++;
			}
		}
		for(int i=0;i<b.length;i++)
		{
		System.out.println(b[i]);
		}

	}

}
