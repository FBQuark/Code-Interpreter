import java.util.Optional;

public class AssignmentNode extends StatementNode {
	private Node target;
	private Node expression;
	
	AssignmentNode(Node targetInput, Node expressionInput) {
		target = targetInput;
		expression = expressionInput;
	}
	
	@Override
	public String toString() {
		String retVal = "Assignment Node: \n";
		Optional<Node> targetOptional = Optional.of(target);
		Optional<Node> expressionOptional = Optional.of(expression);
		
		retVal += "Target Node: " + ifEmpty(targetOptional) + "\n";
		retVal += "Expression Node: " + ifEmpty(expressionOptional) + "\n";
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
	
	public Node getTarget() {
		return target;
	}
	
	public Node getExpression() {
		return expression;
	}
	
	public void setTarget(Node input) {
		target = input;
	}
}
