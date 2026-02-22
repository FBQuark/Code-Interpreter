
public class WhileNode extends StatementNode {
	private Node condition;
	private Node statements;
	
	
	
	public WhileNode(Node conditionInput, Node statementsInput) {
		condition = conditionInput;
		statements = statementsInput;
	}

	@Override
	public String toString() {
		String retVal = "While Node: \n" + "Condition: " + condition.toString() + "\nStatements: " + statements.toString();
		return retVal;
	}
	


}
