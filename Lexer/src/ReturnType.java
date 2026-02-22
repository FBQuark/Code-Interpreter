
public class ReturnType {
	private String returnValue = "";
	enum Action { NORMAL, BREAK, CONTINUE, RETURN, NONE}
	Action currAction;
	// Break means terminate the loop, continue means we end the iteration of the loop early
	
	
	public ReturnType(Action actionInput ) {
		currAction = actionInput;
	}
	
	public ReturnType(Action actionInput, String returnValueInput) {
		currAction = actionInput;
		returnValue = returnValueInput;
	}
	
	public String toString() {
		String retVal = "ReturnType: ";
		
		return retVal;
	}
	
	Action getAction() {
		return currAction;
	}

}
