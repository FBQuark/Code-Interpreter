import java.util.LinkedList;

public class FunctionDefinitionNode extends Node{
	private String functionName = "";
	private LinkedList<String> parameters;
	private LinkedList<StatementNode> statements;
	
	FunctionDefinitionNode() {
		parameters = new LinkedList<>();
		statements = new LinkedList<>();
		
	}

	 public void addStatementList(LinkedList<StatementNode> statementsInterior) {
		 int i = 0;
		 while(i < statementsInterior.size()) {
			 statements.add(statementsInterior.get(i));
		 }
	 }
		 
	 public void setFunctionName(String input) {
		 functionName = input;
	 }
	 
	 public void addParameter(String input) {
		 parameters.add(input);
	 }
	 
	 public String getFunctionName() {
		 return functionName;
	 }
	 
	 public String toString() {
		String retVal = "Name: " +functionName + "\n";
		retVal += "Parameters: " + parameters.toString() + "\n";
		retVal += "Statements: " + statements.toString() + "\n";

		
		return retVal;
	}
	 
	int getNumOfParams() {
		return parameters.size();
	}
	
	LinkedList<StatementNode> getAllStatements() {
		return statements;
	}
	
}
