package Array_progs;

public class removeduplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a= {1,2,3,4,2,1,3,7,5,9,5,7,6,3,2,1,9};
		for(int i=0;i<a.length;i++)
		{
			int c=1;
			for(int j=i+1;j<a.length;j++)
				{
					if(a[i]==a[j])
					{
						c++;
						a[j]=-999;
					}
				}
			
				if(a[i]!=-999 && c==1)
				{
					System.out.println(a[i]+" "+c);
				}
			}

	}

}
