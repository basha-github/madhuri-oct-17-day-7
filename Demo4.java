
public class Demo4 {

	public static void main(String[] args) {
		
		String sentence = "WELCOME TO HYDERABAD. HELLO HOW ARE YOU?";
		// a--
		// b--
		// c--
		// z
		// 26
		int[] count= new int[26];
		
		
		for(int i=0;i<=25;i++) {
			count[i] =0;
		}
		
		int i=0;
		// 97 98 99......
		// 65+25---121
		while(i != sentence.length()) {
			char ch = sentence.charAt(i);
			i++;
			//if(ch ==97) count[ch-97]++;// 97
			//else if(ch ==98) count[ch-97]++;
			//else if(ch ==99) count[ch-97]++;
			//else if(ch ==122) count[ch-97]++;
			if(ch >= 'A' &&  ch <= 'Z') {
				count[ch-65]++;	
			}
			
		}
		// 97  98
		for(int k=0;k<=25;k++) {
			System.out.println((char)(k+65)+"--->"+count[k]);
		}

	}

}
