package Arrays;

public class ZerosEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*int a[]= {3,5,0,2,3,0};
		int j=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				a[j]=a[i];
				j++;
			}
		}
		while(j<a.length) {
			a[j]=0;
			j++;
		}
		for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+" ");
		}*/
		
		//USING SWAP
		
		
		int a[]= {3,5,0,2,3,0};
		int j=0;
		int temp;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				temp=a[i];
				a[i]=a[j];
				a[j]=temp;
				j++;
			}
		}
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]);
		}

	}

}
