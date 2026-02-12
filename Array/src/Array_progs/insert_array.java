package Array_progs;

public class insert_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {10,20,40,50,60};
		int ele=30;
		int index=2;
		int b[] =new int[a.length+1];
		int j=0;
		for(int i=0;i<a.length;i++)
		{
			if(i==index)
			{
				b[j]=ele;
				j++;
			}
			b[j]=a[i];
			j++;
		}
		for(int k=0;k<b.length;k++)
		{
		System.out.println(b[k]);
		
		}
	}

}
