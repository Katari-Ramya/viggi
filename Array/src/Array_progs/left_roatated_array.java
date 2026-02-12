package Array_progs;

public class left_roatated_array {
       public static void main(String[] args) {
				// TODO Auto-generated method stub
				int [] a= {10,20,30,40,50};
				int first=a[0];
				
				for(int i=0;i<a.length-1;i++)
				{
				 a[i]=a[i+1];	
				}
				a[a.length-1]=first;
				for(int i=0;i<a.length;i++)
				{
					System.out.println(a[i]+" ");
				}

			}

		}


	


