
public class Demo2 {

	public static void main(String[] args) {
	
		int[] data = {10,20,30,40,50,
				10,30,40,50,
				10,40,50,
				10,50,
				10,20,30,40,
				10,20,30,40,50,
				10,30,40,50,
				10,40,50,
				10,50,
				10,20,30,40,
				10,20,30,40,50,
				10,30,40,50,
				10,40,50,
				10,50,
				10,20,30,40};
		
	/*	for(int i=0,k=1;i<data.length;i++,k++) {
			System.out.print(data[i]+" ");
			if( k % 5 ==0) {// 0 % 5 ==0
				System.out.println();
			}
		}
		*/
		for(int i=0;i<data.length;) {
			System.out.print(data[i]+" ");
			if( ++i % 5 ==0) {// 0 % 5 ==0
				System.out.println();
			}
		}
		
	}

}
