
public class StringHandler {

	private String document;
	private int index = 0;
	
	StringHandler(String content) {
		document = content;
		index = 0;
	}
	
	char peek(int i) {
		int peekindex = index + i;
		char retVal;
		if(peekindex < document.length()) {
			retVal = document.charAt(peekindex);
			return retVal;
		}
		return '\0'; //no more char
	} 
	
	String peekString(int i) {
		int peekindex = index + i;
		String retVal = "";
		for(int j = index; j<= peekindex; j++) {
			if(peekindex < document.length()) {
				retVal = retVal + document.charAt(j);
			}
			
		}
		return retVal;  
	}
	
	char getChar() {
		if (index < document.length()) {
			char retVal = document.charAt(index);
			index++;
			return retVal;
			
		}
		return '\0'; //end
	}
	
	void swallow(int i) {
		index = index + i;
	}
	
	boolean isDone() {
		if(index  < document.length()) {
			return  false;
		}
		return true;
	}
	
	String remainder() {//NO ACCESSOR USE MAIN METHODS
		return  document.substring(index);
	}
	
	
}
