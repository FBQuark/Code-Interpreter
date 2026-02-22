import java.util.HashMap;
import java.util.LinkedList;
import java.util.function.*;

public class BuiltInFunctionDefinitionNode extends FunctionDefinitionNode {
	private String functionName = "";
	private LinkedList<String> parameters;
	private LinkedList<StatementNode> statements;
	Function<HashMap<String, InterpreterDataType>, String> Execute;
	private boolean isVariadic;
	
	BuiltInFunctionDefinitionNode() {
		parameters = new LinkedList<>();
		statements = new LinkedList<>();	
	}

	BuiltInFunctionDefinitionNode(String name, LinkedList<String> paramList, LinkedList<StatementNode> stateList) {
		functionName = name;
		parameters = paramList;
		statements = stateList;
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
		retVal += "lambda: " + Execute.toString();
		retVal += "isVariadic: " + isVariadic;

		
		return retVal;
	}
	 
	public boolean getVariadic() {
		return isVariadic;
	}

}
