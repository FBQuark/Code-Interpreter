
public class DeleteNode extends StatementNode {
	private Node parameter;
	
	
	
	public DeleteNode(Node parameterInput) {
		parameter = parameterInput;
	}

	@Override
	public String toString() {
		String retVal = "DeleteNode: \nParameter: " + parameter.toString();
		return retVal;
	}
	
	Node getParameter() {
		return parameter;
	}
}
