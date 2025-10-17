
public class DemoForCharCount {

	public static void main(String[] args) {
		
		String sentence = "zwelcometohyderabadhellohowareyouz";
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
		// 96 98 99......
		// 96+25---121
		while(i != sentence.length()) {
			char ch = sentence.charAt(i);
			i++;
			//if(ch ==97) count[ch-97]++;// 97
			//else if(ch ==98) count[ch-97]++;
			//else if(ch ==99) count[ch-97]++;
			//else if(ch ==122) count[ch-97]++;
			
			count[ch-97]++;
		}
		// 97  98
		for(int k=0;k<=25;k++) {
			System.out.println((char)(k+97)+"--->"+count[k]);
		}

	}

}
