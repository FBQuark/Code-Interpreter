import java.util.LinkedList;


public class ProgramNode extends Node{
	private LinkedList<BlockNode> beginNodes;
	private LinkedList<BlockNode> endNodes;
	private LinkedList<BlockNode> otherNodes;
	private LinkedList<FunctionDefinitionNode> functionNodes;
	
	ProgramNode() {
		beginNodes = new LinkedList<>();
		endNodes = new LinkedList<>();
		otherNodes = new LinkedList<>();
		functionNodes = new LinkedList<>();
		
	}
	
	public void beginNodeAdd(BlockNode input) {
		beginNodes.add(input);
	}
	
	public void endNodeAdd(BlockNode input) {
		endNodes.add(input);
	}
	
	public void otherNodeAdd(BlockNode input) {
		otherNodes.add(input);
	}
	
	public void FunctionNodeAdd(FunctionDefinitionNode input) {
		functionNodes.add(input);
	}
	
	public int getFunctionNodeNum() {
		return functionNodes.size();
	}
	
	public FunctionDefinitionNode getFunctionNode(int num) {
		return functionNodes.get(num);
	}
	
	public String toString() {
		String retVal = "BEGIN Nodes:" +  "\n" + toStringInternal1(beginNodes) + "\n";
		retVal += "OTHER Nodes:" +  "\n" + toStringInternal1(otherNodes) + "\n";
		retVal += "END Nodes:" +  "\n" + toStringInternal1(endNodes) + "\n";
		retVal += "FunctionDefinition Nodes:" + "\n" + toStringInternal2() + "\n";
		return retVal;
		
	}
	
	
	
	public String toStringInternal1(LinkedList<BlockNode> input) {
		String retVal = "";
		for(int i = 0; i<input.size(); i++) {
			retVal += input.get(i).toString() + "\n" + "\n";
		}
		return retVal;
	}
	
	public String toStringInternal2() {
		String retVal = "";
		for(int i = 0; i<functionNodes.size(); i++) {
			retVal += functionNodes.get(i).toString() + "\n" + "\n";
		}
		return retVal;
	}
	
	
	public LinkedList<BlockNode> getBeginBN() {
		return beginNodes;
	}
	
	public LinkedList<BlockNode> getEndBN() {
		return endNodes;
	}
	
	public LinkedList<BlockNode> getOtherBN() {
		return otherNodes;
	}
	
	public LinkedList<FunctionDefinitionNode> getFDN() {
		return functionNodes;
	}
}