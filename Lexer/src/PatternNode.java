
public class PatternNode extends Node{
	private String pattern = "";
	
	PatternNode(String input) {
		pattern = input;
	}
	
	public String toString() {
		String retVal = "Pattern Node: \n" + "Pattern: " + pattern;
		return retVal;
	}
}
