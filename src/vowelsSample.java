
public class vowelsSample {

	public static void main(String[] args) {
		
		String str = "npama";
		
		Boolean VowelPresence = containsVowels(str);
		
if(VowelPresence) {
	
	System.out.println("Yes");
}
else
{System.out.println("No");}
	
	}

	public static Boolean containsVowels(String str) {
		str=str.toLowerCase();
		String vowels = "aeiou";
		for(char ch:str.toCharArray()) {
			// if each characters of string in vowels not found then it returns -1.
			if(vowels.indexOf(ch) != -1) {
				return true;
			}
			return false ;
		}
			
		
		return true;
	}

}
