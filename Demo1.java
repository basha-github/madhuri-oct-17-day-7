
public class Demo1 {

	public static void main(String[] args) {
	
		// int a1,a2....... a1000;
		int a[] = new int[10];
		
		for(int i=0,k=100;i<=9;i++) {
		
			a[i]=k;// a[0]=100,,a[1]=200
			k=k+100;// 100+1002==..200
				
		}
		
		
		
		
		for(int i=0;i<=9;i++) {
			System.out.print(a[i]+" ");
				
		}
		
		
		
		
	}

	
}
