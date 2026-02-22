import java.util.Optional;

public class IfNode extends StatementNode {
	Node condition;
	Node block;
	Optional<Node> next;
	
	public IfNode(Node conditionInput, Node blockInput) {
		block = blockInput;
		condition = conditionInput;
	}
	
	public void addNext(Node nextInput) {
		
		next = Optional.of(nextInput);
	}

	@Override
	public String toString() {
		String retVal = "IfNode: \nCondition: " + condition + "\nBlock: " + block + "\nNextIfNode: ";
		String nextCheck = "No Node Present: ";
		if(Optional.of(next).isPresent()) {
			nextCheck = next.toString();
		}
		return retVal + nextCheck;
	}
	
	Node getCondition() {
		return condition;
	}
	
	Node getBlock() {
		return block;
	}
	
	Optional<Node> getNext() {
		return next;
	}

}
