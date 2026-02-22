import java.util.Optional;

public class TernaryNode extends Node {
	private Node expression;
	private Node trueCase;
	private Node falseCase;
	
	
	
	TernaryNode(Node expressionInput, Node trueCaseInput, Node falseCaseInput) {
		trueCase = trueCaseInput;
		falseCase = falseCaseInput;
		expression = expressionInput;
		
	}
	
	@Override 
	public String toString() {
		String retVal = "TernaryNode: \n";
		retVal  += "Expression: " + ifEmpty(Optional.of(expression)) + "\n";
		retVal  += "TrueCase: " + ifEmpty(Optional.of(trueCase)) + "\n";
		retVal  += "FalseCase: " + ifEmpty(Optional.of(falseCase)) + "\n";
		return retVal;
	}
	
	public String ifEmpty(Optional<Node> input) {
		String retVal = "No Node Present";
		if(input.isEmpty()) {
			return retVal;
		} else {
			retVal = input.get().toString();
			return retVal;
		}
	}
	
	public Node getExpression() {
		return expression;
	}
	
	public Node getTrueCase() {
		return trueCase;
	}
	
	public Node getFalseCase() {
		return falseCase;
	}
}
