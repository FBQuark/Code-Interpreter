import java.util.Optional;

public class OperationNode extends Node{
	private Node left;
	private Optional<Node> right;
	enum Operations {EQ, NE, LT, LE, GT, GE, AND, OR, NOT, MATCH ,NOTMATCH, 
		DOLLAR, PREINC, POSTINC, PREDEC, POSTDEC, UNARYPOS, UNARYNEG, IN, EXPONENT,
		ADD, SUBTRACT, MULTIPLY, DIVIDE, MODULO, CONCATENATION}
	private Operations operative;
	/*
	 * a++; // this is a unary operation - only one operand and one operation
		a + b; // this is a binary operation - two operands and one operation
	 */
	//unary constructor
	OperationNode(Node leftInput, Operations operationsInput) {
		left = leftInput;
		operative = operationsInput;
		right = Optional.empty();
	
		
	}
	//binary constructor
	OperationNode(Node leftInput, Optional<Node> rightInput, Operations operationsInput) {
		left = leftInput;
		right = rightInput;
		operative = operationsInput;
		
		
	}
	
	public String toString() {
		String retValLeft = "";
		String retValRight = "";
		Optional<Node> leftCheck = Optional.of(left);
		if(leftCheck.isEmpty()) {
			retValLeft  = "No Node Present";
		} else {
			retValLeft = left.toString();
		}
		if(right.isEmpty()) {
			retValRight = "No Node Present";
		} else {
			retValRight = right.get().toString();
		} 
		 
		
		String retVal = "OperationNode: \n" + "Left Node: " + retValLeft + "\n";
		retVal += "Right Node: " + retValRight + "\n";
		retVal += "Operation: " + operative;
		return retVal;
	
	}
	
	public Operations getOperative() {
		return operative;
	}
	
	public Node getLeft() {
		return left;
	}
	
	public Optional<Node> getRight() {
		return right;
	}
	
}
