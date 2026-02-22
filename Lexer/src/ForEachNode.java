
public class ForEachNode extends StatementNode{
	private Node conditionLeft;
	private Node conditionMiddle;
	private Node conditionRight;
	private Node statements;
	
	
	
	
	public ForEachNode(Node leftInput, Node middleInput, Node rightInput, Node statementsInput ) {
		conditionLeft = leftInput;
		conditionMiddle = middleInput;
		conditionRight = rightInput;
		statements = statementsInput;
	}

	
	@Override
	public String toString() {
		String retVal = "ForEachNode: \nConditions:\n ConditionLeft: " + conditionLeft.toString() 
		+ "\nConditionMiddle: " + conditionMiddle.toString() + "\nConditionRight: " + conditionRight.toString();
		retVal+= "\nStatements: " + statements.toString();
		return retVal;
	}
	
}
