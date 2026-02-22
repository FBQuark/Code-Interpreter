
public class ConstantNode extends Node{
	private String constant = "";
	
	ConstantNode(String input) {
		constant = input;
	}
	
	public String toString() {
		return "Constant Value : " + constant;
	}
	
	public String getConstant() {
		return constant;
	}
}
