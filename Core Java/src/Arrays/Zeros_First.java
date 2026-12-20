package Arrays;

public class Zeros_First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*int a[]= {3,5,0,2,3,0};
		int j=a.length-1;
		for(int i=a.length-1;i>=0;i--) {
			if(a[i]==0) {
				a[j]=a[i];
				j++;
			}
		}
		while(j>0) {
			a[j]=0;
			j--;
		}
		for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+" ");
		}*/
		
		//USING SWAP
		
				int a[]= {3,5,0,2,3,0};
				int j=0;
				int temp;
				for(int i=0;i<a.length;i++) {
					if(a[i]==0) {
						temp=a[i];
						a[i]=a[j];
						a[j]=temp;
						j++;
					}
				}
				for(int i=0;i<a.length;i++) {
					System.out.print(a[i]+" ");
				}
	}

}
