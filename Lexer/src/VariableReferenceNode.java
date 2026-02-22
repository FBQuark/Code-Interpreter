import java.util.Optional;

public class VariableReferenceNode extends Node{
	private String variableName = "";
	Optional<Node> index;
	
	VariableReferenceNode(String variableNameInput, Optional<Node> indexInput) {
		variableName = variableNameInput;
		index = indexInput;
	}
	
	VariableReferenceNode(String variableNameInput) {
		variableName = variableNameInput;
		index = Optional.empty();
	}
	
	@Override
	public
	 String toString() {
		String indextoString = "";
		if(index.isEmpty()) {
			indextoString = "No Index Present";
		} else {
			indextoString  = index.get().toString();
		}
		String retVal = "VariableReferenceNode\n" + "Variable Name: " +  variableName +  "\n" 
				+ "Index: " + indextoString + "\n";
		return retVal;
	}
	
	public Optional<Node> getIndex() {
		return index;
	}
	
	public String getName() {
		return variableName;
	}
}
	
