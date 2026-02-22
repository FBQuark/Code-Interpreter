import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;


public class Interpreter {
	//Hashmap to store global variables
	private HashMap<String, InterpreterDataType> globalVars = new HashMap();
	//Hashmap to store fucntion definitions
	private HashMap<String, FunctionDefinitionNode> functionPhone = new HashMap();
	LineManager lM;
	ProgramNode program;

	//Contstructor for the Interpreter class 
	public Interpreter(ProgramNode programInput, Path fileInput) throws IOException {
		boolean pathProvided;
		program = programInput;
		//check if a path is provided
		if(fileInput != null) {
			pathProvided = true;
		} else pathProvided = false;
		
		//Initializes LineManager
		if(pathProvided == true) {
			lM = new LineManager(Files.readAllLines(fileInput));	
		} else if(pathProvided == false) {
			List<String> emptyList = null;
			lM = new LineManager(emptyList);
		}
		
		//Initializes the global variables with their default values
		globalVars.put("FILENAME", new InterpreterDataType(fileInput.toString()));
		globalVars.put("FS", new InterpreterDataType(" "));
		globalVars.put("OFMT", new InterpreterDataType("%.6g"));
		globalVars.put("OFS", new InterpreterDataType(" "));
		globalVars.put("ORS", new InterpreterDataType("\n")); 
		globalVars.put("NF", new InterpreterDataType("0"));
		globalVars.put("NR", new InterpreterDataType("0"));
		globalVars.put("FNR", new InterpreterDataType("0"));

		//populate the hashmap
		for(int i = 0; i<program.getFunctionNodeNum(); i++) {
			functionPhone.put(program.getFunctionNode(i).getFunctionName(), program.getFunctionNode(i));
		}
		//set up the lambda functions
		LambdaSetup();
		
		
	}
	
	//The unfinished lambda function setup
	public void LambdaSetup( ) {
		//how to implement one of the lambda functions
		BuiltInFunctionDefinitionNode print = new BuiltInFunctionDefinitionNode("print", null, null);
		print.Execute = this::printImplementation;
		
		
	}
	
	//Implementation of the print function
	String printImplementation(HashMap<String, InterpreterDataType> input) {
		return "" ;
	}
	
	//The inner class for managinf the lines of the  
	public class LineManager {
		private List<String> inputReader;
		  
		//LineManager constructor
		public LineManager(List<String> inputReaderInput) {
			inputReader = inputReaderInput;
		}
		
		/*This method will get the next line and split it by looking at the global variables to find "FS" - 
		 * the field separator; you can use String.split for this. It will assign $0, $1, et.c It will set NF. 
		 * It should return false if there is not line to split. It should update the NR and FNR variables
		 */
		public boolean SplitAndAssign() {
			String currentLine = "";
			//Check if inputReader null to prevent nullreference exception
			if(inputReader == null) return false;
			//get curr line
			int fNR = Integer.valueOf(globalVars.get("FNR").toString());
			currentLine = inputReader.get(fNR);
			//check if curr line is empty
			if(currentLine.isEmpty()) return false;
			//split the current line using field separator
			String fS = globalVars.get("FS").toString();
			String[] currLineArr = currentLine.split(fS);
			//Assign values to the global variables 
			for(int i = 0; i<currLineArr.length; i++) {
				globalVars.put("$" + i, new InterpreterDataType(currLineArr[i]));
			}
			//Update value numbers
			globalVars.put("NF", new InterpreterDataType(String.valueOf(currLineArr.length)));
			globalVars.put("FNR", new InterpreterDataType(String.valueOf(fNR++)));
			int nR = Integer.valueOf(globalVars.get("FNR").toString());
			globalVars.put("NR", new InterpreterDataType(String.valueOf(nR++)));
			return true;
		}
	}
	
	//Method to get the IDT from a node, the ParseOperation() of interpreter
	public InterpreterDataType GetIDT(Node nodeInput, HashMap<String, InterpreterDataType> localVars) {
		InterpreterDataType idt = new InterpreterDataType();
		boolean flag = false;
		//Check the type of node and process accordingly
		if(nodeInput instanceof AssignmentNode) {
			Node target = ((AssignmentNode) nodeInput).getTarget();
			if(target instanceof VariableReferenceNode) flag = true;
			else if(target instanceof OperationNode) {
				if(((OperationNode) target).getOperative() == OperationNode.Operations.DOLLAR) flag = true;
			}
			if(flag == false) throw new IllegalArgumentException("AssignmentNode.target invalid node Type, GetIDT");
			else {	
				idt = GetIDT(((AssignmentNode) nodeInput).getExpression(), null);
				//set the target's value to the result. 
				return idt;
			}
			
			//var t = ((AssignmentNode) nodeInput).getTarget();
			//retVal = (InterpreterDataType) t;
		} else if(nodeInput instanceof ConstantNode) {
			return new InterpreterDataType(((ConstantNode) nodeInput).getConstant());
		} else if(nodeInput instanceof FunctionCallNode) {
			return new InterpreterDataType(RunFunctionCall((FunctionCallNode) nodeInput, localVars));
		} else if(nodeInput instanceof PatternNode) {
			throw new IllegalArgumentException("Trying to pass pattern to a function or assignment. (GetIDT)");
		} else if(nodeInput instanceof TernaryNode) {   
			var condition = (((TernaryNode) nodeInput).getExpression());
			if(condition != null) {
				var caseType = ((TernaryNode) nodeInput).getTrueCase();
				if(caseType == null) {
					caseType = ((TernaryNode) nodeInput).getFalseCase();			
				}
				return new InterpreterDataType(caseType.toString());
			}
		} else if(nodeInput instanceof VariableReferenceNode) {
			if(((VariableReferenceNode) nodeInput).getIndex().isEmpty()) {
				String varName = ((VariableReferenceNode) nodeInput).getName();
				if(localVars.containsKey(varName)) {
					return localVars.get(varName);
				} else if(globalVars.containsKey(varName)) {
					return globalVars.get(varName);
				} else throw new IllegalArgumentException("variable not found in local or global hashmap. GetIDT.VariableReferenceNode");
			} else {
				var index = ((VariableReferenceNode) nodeInput).getIndex().get();
				InterpreterDataType idtVarRef = new InterpreterDataType();
				
				if(localVars.containsKey(index.toString())) { 
					idtVarRef = localVars.get(index.toString());
					if(idtVarRef instanceof InterpreterArrayDataType) {
						return idtVarRef;
					} else throw new IllegalArgumentException("Variable is not IADT, IDT instead. GetIDT.VariableReferenceNode");
					
				} else if(globalVars.containsKey(index.toString())) {
					idtVarRef = globalVars.get(index.toString());
					if(idtVarRef instanceof InterpreterArrayDataType) {
						return idtVarRef;
					} else throw new IllegalArgumentException("Variable is not IADT, IDT instead. GetIDT.VariableReferenceNode");
				} else {
					throw new IllegalArgumentException("Variable not found. GetIDt.VariableReferenceNode");
				}
			}
		} else if(nodeInput instanceof OperationNode) {
			Node left = ((OperationNode) nodeInput).getLeft();
			Optional<Node> right = ((OperationNode) nodeInput).getRight();
			InterpreterDataType leftIDT = GetIDT(left, null);
			InterpreterDataType rightIDT = new InterpreterDataType();
			boolean rightPresent = false;
			boolean rightPatternNode = false;
			if(right.isPresent()) {
				rightPresent = true;
			}
			OperationNode.Operations direction  = ((OperationNode) nodeInput).getOperative();
			if(direction == OperationNode.Operations.MATCH || direction == OperationNode.Operations.NOTMATCH) {
				rightPatternNode = true;
			} else {
				rightIDT = GetIDT(right.get(), null);
			}
			
			if(rightPatternNode == false) {
				if(direction == OperationNode.Operations.ADD || direction == OperationNode.Operations.SUBTRACT || direction == OperationNode.Operations.MULTIPLY  ||
						direction == OperationNode.Operations.DIVIDE || direction == OperationNode.Operations.EXPONENT || direction == OperationNode.Operations.MODULO) {
					String leftS = leftIDT.toString();
					float leftF = Float.parseFloat(leftS);
					String rightS = rightIDT.toString();
					float rightF = Float.parseFloat(rightS);
					float completed;
					String intoIDT = "";
					 
					if(direction == OperationNode.Operations.ADD) {
						completed = leftF + rightF;
						intoIDT = String.valueOf(completed);
						idt = new InterpreterDataType(intoIDT);
						return idt;
					}
					
					if(direction == OperationNode.Operations.SUBTRACT) {
						completed = leftF - rightF;
						intoIDT = String.valueOf(completed);
						idt = new InterpreterDataType(intoIDT);
						return idt;
					}
					
					if(direction == OperationNode.Operations.MULTIPLY) {
						completed = leftF * rightF;
						intoIDT = String.valueOf(completed);
						idt = new InterpreterDataType(intoIDT);
						return idt;
					}
					
					if(direction == OperationNode.Operations.DIVIDE) {
						completed = leftF / rightF;
						intoIDT = String.valueOf(completed);
						idt = new InterpreterDataType(intoIDT);
						return idt;
					}
					
					if(direction == OperationNode.Operations.EXPONENT) {
						double math = Math.pow(leftF, rightF);
						intoIDT = String.valueOf(math);
						idt = new InterpreterDataType(intoIDT);
						return idt;
					}
					
					if(direction == OperationNode.Operations.MODULO) {
						completed = leftF % rightF;
						intoIDT = String.valueOf(completed);
						idt = new InterpreterDataType(intoIDT);
						return idt;
					}
					
				}
				
				if(direction == OperationNode.Operations.EQ || direction == OperationNode.Operations.NE) { 
					String leftS = leftIDT.toString();
					String rightS = rightIDT.toString();
					float leftF = Float.parseFloat(leftS);
					float rightF = Float.parseFloat(rightS);
					
					if(direction == OperationNode.Operations.EQ) {
						if(leftF == rightF) {
							return new InterpreterDataType("true");
							
						} else {
							return new InterpreterDataType("false");
						}
					} else {
						if(leftF != rightF) {
							return new InterpreterDataType("true");
							
						} else {
							return new InterpreterDataType("false");
						}
					}
					
				}
				
				if(direction == OperationNode.Operations.AND || direction == OperationNode.Operations.OR || direction == OperationNode.Operations.NOT ) {
					if(direction == OperationNode.Operations.AND) {
						boolean falseCheck = false;
						String leftS = leftIDT.toString();
						float leftF = Float.parseFloat(leftS);
						String rightS = rightIDT.toString();
						float rightF = Float.parseFloat(rightS);
						if(leftF == 0 || rightF == 0) {
							falseCheck = true;
						}
						
						if(leftS.equals("") || leftS.equals("true") || rightS.equals("") || rightS.equals("true")) {
							falseCheck = true;
						}
						
						if(falseCheck) {
							return new InterpreterDataType("false");
						} else {
							return new InterpreterDataType("true");
						}
					}
				}
				
				if(direction == OperationNode.Operations.CONCATENATION) {
					String leftS = leftIDT.toString();
					String rightS = rightIDT.toString();
					String retVal = leftS.concat(rightS);
					return new InterpreterDataType(retVal);
				}
				
			
				
				
				
				
				
				
				
				
				
				
				
			}
			
			
			
			
			
		}
		
		
		return null;
	}
	
	//Method to run Function Call Nodes
	// follows the method given for running a function call straight from the instructions
	public String RunFunctionCall(FunctionCallNode input , HashMap<String, InterpreterDataType> localVars) {
		LinkedList<Node> funcCallParams = input.getParams();
		LinkedList<FunctionDefinitionNode> fdns = program.getFDN();
		String fcnName = input.getName();
		FunctionDefinitionNode currNode;
		Optional<FunctionDefinitionNode> nodeFound = Optional.empty();
		String retVal = "";
		boolean isVariadic = false;
		BuiltInFunctionDefinitionNode biNodeFound;
		Node[] nodeArr;
		HashMap<String, InterpreterDataType> funcRunner = new HashMap<String, InterpreterDataType>();
		for(int i = 0; i<fdns.size(); i++) {
			currNode = fdns.get(i);
			if(currNode.getFunctionName().equalsIgnoreCase(fcnName));
			nodeFound = Optional.of(currNode);
		}
			if(funcCallParams.size() != nodeFound.get().getNumOfParams()) {
				throw new IllegalArgumentException("Number of paramters in nodes do not match (RunFunctionCall())");
			}
		if(nodeFound.get() instanceof BuiltInFunctionDefinitionNode) {
			biNodeFound = (BuiltInFunctionDefinitionNode) nodeFound.get();
			isVariadic = biNodeFound.getVariadic();
		}
		if(!isVariadic) {
			for(int i = 0; i<nodeFound.get().getNumOfParams(); i++) {
				funcRunner.put(nodeFound.get().getFunctionName(), GetIDT(input.getParams().get(i++), localVars ));
			}
			
			if(nodeFound.get() instanceof BuiltInFunctionDefinitionNode) {
			
				
				BuiltInFunctionDefinitionNode nodefoundTransfer  = (BuiltInFunctionDefinitionNode) nodeFound.get();
				
					retVal = nodefoundTransfer.Execute.apply(funcRunner);
					return retVal;
				}  
		}
		
		/*
		 * Variadic are a little different (but only a little).
		 *  We follow the same mapping process for all but the last variable. 
		 *  For the last variable, we make an array and put all of the remaining values from the functionCallNode into that array. 
		 *  All variadic functions are built-in in our implementation, so we can then directly call Execute.
		 */
		if(isVariadic) {
			for(int i = 0; i<nodeFound.get().getNumOfParams() ; i++) {
				if(i == nodeFound.get().getNumOfParams() -1 ) {
					nodeArr = new Node[input.getParams().size() -i];
					for(int j = i; j<input.getParams().size(); j++) {
						nodeArr[j] = input.getParams().get(j);
					}	
				} else {
					funcRunner.put(nodeFound.get().getFunctionName(), GetIDT(input.getParams().get(i++), localVars ));
				}	
			}
		}
	
		return InterpretListOfStatements(nodeFound.get().getAllStatements(), funcRunner).toString();
	}
	
	//Method that processes statementNodes and gives a return type depending on the type of Statement Node.
	ReturnType ProcessStatement(HashMap<String, InterpreterDataType> localVars, StatementNode stmt) {
		//figures out what type of Node it is and deals with it accordingly
		 if (stmt instanceof BreakNode) {
			ReturnType.Action retVal = ReturnType.Action.BREAK;
			return new ReturnType(retVal);
		} else if (stmt instanceof ContinueNode) {
			ReturnType.Action retVal = ReturnType.Action.CONTINUE;
			return new ReturnType(retVal);
		} else if (stmt instanceof DeleteNode) {
			DeleteNode castTransfer = (DeleteNode) stmt;
			Node param = castTransfer.getParameter();
			String name = "";
			if(param instanceof VariableReferenceNode) {
				name = ((VariableReferenceNode) param).getName();
			}
			InterpreterDataType deleteVal = localVars.get(name);
			if(deleteVal == null) {
				deleteVal = globalVars.get(name);
			}
			
		} else if (stmt instanceof DoWhileNode) {
			ReturnType retVal;
			boolean flag = false;
			do {
				InterpreterDataType condition = GetIDT(stmt, localVars);
				if(condition.toString() == "wrong")  {
					throw new IllegalArgumentException("condition is wrong, ProcessStatement");
				}
				DoWhileNode castTransfer = (DoWhileNode) stmt;
				
				LinkedList<StatementNode> statements = castTransfer.getStatements().getStatementsB();
				retVal = InterpretListOfStatements(statements, localVars);
			
				if(retVal.getAction() == ReturnType.Action.BREAK) {
					flag = true;
				}else if(retVal.getAction() == ReturnType.Action.RETURN){
					return retVal;
				}
				
			} while(flag == false );
		} else if (stmt instanceof ForNode) {
			
		} else if (stmt instanceof ForEachNode) {
			
		}  else if (stmt instanceof IfNode) {
			IfNode castTransfer = (IfNode) stmt;
			Node condition = castTransfer.getCondition();
			do {
				if(condition == null) {
					BlockNode bNode = (BlockNode) castTransfer.getBlock();
					ReturnType retVal = InterpretListOfStatements(bNode.getStatementsB(), localVars);
					if(retVal.getAction() != ReturnType.Action.NONE) {
						return retVal;
					}
				}
				if(castTransfer.getNext().isPresent()) {
					castTransfer = (IfNode) castTransfer.getNext().get();
					condition = castTransfer.getCondition();
				}
				
				
			
			} while(true);
			
			
			
		} else if (stmt instanceof ReturnNode) {
			ReturnNode cstmt = (ReturnNode) stmt;
			Node returnVal = cstmt.getReturnVal();
			if(returnVal != null) {
				InterpreterDataType evaluated = GetIDT(cstmt, localVars);
				return new ReturnType(ReturnType.Action.RETURN, evaluated.toString());
			}
		} else if (stmt instanceof WhileNode) {
			
		} else {
			InterpreterDataType lastCall = GetIDT(stmt, localVars);
			if(lastCall != null) {
				return new ReturnType(ReturnType.Action.NORMAL);
			} else {
				throw new IllegalArgumentException("Unexpected Node Type Expected, Node Type Found: " + stmt.toString());
			}
			
			
		}
		
		
		return null;
	}
	
	ReturnType InterpretListOfStatements(LinkedList<StatementNode> statements, HashMap<String, InterpreterDataType> localVars) {
		return new ReturnType(ReturnType.Action.NONE);
	}
	
	/*
	 * Create a method called “InterpretProgram”. It should run each of the “BEGIN” blocks
	 *  (calling a new method called “InterpretBlock” for each one).
	 *   It should then call LineManager’s SplitAndAssign, and for every record,
	 *   call InterpretBlock() on every one of the blocks that are not BEGIN or END.
	 *   Outside of that loop, it should call InterpretBlock() on each of the END blocks.
	 */
	void InterpretProgram(ProgramNode program, HashMap<String, InterpreterDataType> localVars) {
		LinkedList<BlockNode> begins = program.getBeginBN();
		LinkedList<BlockNode> ends = program.getEndBN();
		LinkedList<BlockNode> others = program.getOtherBN();
		BlockNode currNode;
		
		for(int i=0; i<begins.size(); i++) {
			currNode = begins.get(i);
			InterpretBlock(currNode, localVars);
		}
		
		lM.SplitAndAssign();
		String nrStr = globalVars.get("NR").toString();
		int nr = Integer.valueOf(nrStr);
		
		for(int i = 0; i<nr; i++) {
			currNode = others.get(i);
			InterpretBlock(currNode, localVars);
		}
		
		
		
		for(int i=0; i<ends.size(); i++) {
			currNode = ends.get(i);
			InterpretBlock(currNode, localVars);
		}
		
	}
	
	void InterpretBlock(BlockNode input, HashMap<String, InterpreterDataType> localVars) {
		Optional<Node> condition = input.getCondition();
		LinkedList<StatementNode> statements = input.getAllStatements();
		StatementNode currNode;
		boolean allSysGo = true;
		if(condition.isPresent()) {
			//test to see if it is true
			InterpreterDataType isTrue = GetIDT(condition.get(), localVars);
			if(isTrue.toString().equalsIgnoreCase("false")) {
				allSysGo = false;
			} 
		}
		
		if(allSysGo) {
			for(int i = 0; i<statements.size(); i++) {
				currNode = statements.get(i);
				ProcessStatement(localVars, currNode);
			}
		}
	}
	
	
}

