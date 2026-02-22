import java.util.LinkedList;
import java.util.Optional;

public class BlockNode extends Node{
	LinkedList<StatementNode> statements = new LinkedList<>();
	Optional<Node> condition;
	
	public void addStatement(StatementNode input) {
		statements.add(input);
		return;
	}
	
	public LinkedList<StatementNode> getAllStatements() {
		return statements;
	}
	
	@Override
	public String toString() {
		String retVal = "BlockNode: \n";
		 retVal += "Condition:" + ifEmpty(condition) + "\n";
		retVal += "Statements: " + StatementsToString();
		return retVal;
	}
	
	public String ifEmpty(Optional<Node> input) {
		String retVal = "No Node Present";
		if(input == null) {
			return retVal;
		} else if(input.isEmpty()) {
			return retVal;
		}  else {
			retVal = input.get().toString();
			return retVal;
		}
	}
	
	public String StatementsToString() {
		String retVal = "";
		if(statements.size() == 0) {
			return "No Statements Present";
		} else {
			for(int i = 0; i<statements.size(); i++) {
				retVal = "Statement " +  (i+1) + ": " + statements.get(i).toString();
				
			}
			return retVal;
		}
	}
	
	LinkedList<StatementNode> getStatementsB() {
		return statements;
	}
	
	public Optional<Node> getCondition() {
		return condition;
	}
}
