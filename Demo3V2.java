
public class Demo3V2 {

	public static void main(String[] args) {


		long num = 73210876312399l;
		
		int r=0;
		int[] c = new int[10];
		
		for(int i=0;i<=9;i++) {
			c[i]=0;
		}
		
		while(num != 0) {
			r = (int)(num % 10);
			num = num /10;
			
			c[r]++;// c[5]++
			
				
		}
		
		for(int i=0;i<=9;i++) {
			System.out.println(i+"---->"+c[i]);
				
		}
		
		
	}

}
