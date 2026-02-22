
public class ReturnNode extends StatementNode {
	Node returnVal;
	

	public ReturnNode(Node pOpInput) {
		returnVal = pOpInput;
		
	}

	@Override
	public String toString() {
		String retVal = "Return Node: \n" + "Contents: " + returnVal.toString();
		return retVal;
	}

	Node getReturnVal() {
		return returnVal;
	}
}
