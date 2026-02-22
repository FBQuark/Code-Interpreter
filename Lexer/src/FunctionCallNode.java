import java.util.LinkedList;
import java.util.Optional;

public class FunctionCallNode extends StatementNode {
	private Node lValueName;
	private LinkedList<Node> parameters = new LinkedList<Node>();
	
	FunctionCallNode(Node nameInput) {
		lValueName = nameInput;
		
	}
	
	void AddParameter(Node input) {
		parameters.add(input);
		return;
	}
	
	public String toString() {
		String retVal = "FunctionCallNode: \n" + "Name: " +
	lValueName + "\nParameters: " + parameters.toString();
		return retVal;
	}
	
	LinkedList<Node> getParams() {
		return parameters;
	}
	
	String getName() {
		Optional<VariableReferenceNode> namegetter1 = Optional.empty();
		if(lValueName instanceof VariableReferenceNode) {
			namegetter1 = Optional.of((VariableReferenceNode) lValueName);
		}
		 return namegetter1.get().getName();
		
	}
}
