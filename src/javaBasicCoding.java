//count capital and small letters

public class javaBasicCoding {

	public static void main(String[] args) {
		
		String s = "Welcome To THE World";
		int lower = 0;
		int upper = 0;
		 
		for(int i=0;i<s.length();i++){
			
			char ch= s.charAt(i);
			if(ch>=65 && ch<97)
			{
				upper++;
				
			}
			else
			{
				lower++ ;
			}
		
		}
		System.out.println("lower"+lower);
		System.out.println("upper"+upper);
	}

}
