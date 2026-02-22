
public class ForNode extends StatementNode {
	Node conditionLeft;
	Node conditionRight;
	Node statements;
	

	public ForNode(Node conditionLeftInput, Node conditionRightInput, Node statementsInput) {
		conditionLeft = conditionLeftInput;
		conditionRight = conditionRightInput;
		statements = statementsInput;
	}

	@Override
	public String toString() {
		String retVal = "For Node: \n" + "ConditionLeft: " + conditionLeft.toString() + "ConditionRight: " + conditionRight.toString() + "\nStatements: " + statements.toString();
		return retVal;
	}
	


}
