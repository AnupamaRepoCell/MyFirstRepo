
public class simpleVowelsCoding {

	public static void main(String[] args) {
		
		String str = "apnpmkjhgf";
		Boolean hasVowels=containsVowels(str);
		int count=0;
		char ch=str.charAt(count)
		for(int i=0;i<str.length();i++ ) {
		if(char ch:str.charAt(i)=="a" || {
			
			continue;
		}
		}
        
		System.out.println("is string has vowels: "+hasVowels); 
		System.out.println("count of vowels : "+count);
		}
	
	
	public static Boolean containsVowels(String str) {
		str = str.toLowerCase();
		String vowels = "aeiou";
		
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			
			if(vowels.indexOf(ch) != -1) {
				
				return true;
				
				
				
				
			}
			
			
		
		}
		return false;
	
	}

}

