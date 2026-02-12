package Array_progs;

public class nth_roated_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int [] a= {10,20,30,40,50};
       int n=2;
       for(int k=0;k<n;k++)
       {
    	   int last =a[a.length-1];
    	   for(int i=a.length-1;i>0;i--)
    	   {
    		   a[i]=a[i-1];
       }
    	   a[0]=last;
	}
       for(int i=0;i<a.length;i++)
       {
    	   System.out.println(a[i]+" ");
       }

}
}
