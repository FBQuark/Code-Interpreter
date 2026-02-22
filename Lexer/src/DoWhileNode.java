
public class DoWhileNode extends StatementNode {
	Node condition;
	BlockNode statements; 
	
	public DoWhileNode(Node conditionInput, BlockNode statementsInput) {
		condition = conditionInput;
		statements = statementsInput;
	}

	@Override
	public String toString() {
		String retVal = "While Node: \n" + "Condition: " + condition.toString() + "\nStatements: " + statements.toString();
		return retVal;
	}
	
	BlockNode getStatements() {
		return statements;
	}

}
