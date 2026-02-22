import java.util.LinkedList;
import java.util.Optional;





public class Parser {
	private TokenManager tM;
	
	
	Parser(LinkedList<Token> content) {
		tM = new TokenManager(content);
		
	}
	
	boolean AcceptSeparators() {
		if(tM.MatchAndRemove(Token.TokenType.SEPARATOR).isEmpty()) {
			return false;
		} else {
			while(tM.MatchAndRemove(Token.TokenType.SEPARATOR).isPresent()) {
				
			}
		return true;	
		}
	}
	/*
	 * Create a Parse method that returns a ProgramNode. 
	 * While there are more tokens in the TokenManager, 
	 * it should loop calling two other methods – ParseFunction()
	 *  and ParseAction(). If neither one is true, 
	 *  it should throw an exception.
	
	bool ParseFunction(ProgramNode) 
	
	bool ParseAction(ProgramNode) 

	 */
	ProgramNode Parse() {
		ProgramNode program = new ProgramNode();
		while(tM.MoreTokens()) {
			
			boolean flag1 = ParseFunction(program);
			
			boolean flag2 =	ParseAction(program);
		
			if(flag1 && flag2 == false) {
			throw new IllegalArgumentException("Initial Double False on ParseFunction and ParseAction");
			}
		
		}
		return program;
	}
	
	/*ParseFunction should return false if this is not a function. If it is a function, it should create 
	 * the FunctionDefinitionNode, populate it with name and parameters and add it to the ProgramNode’s 
	 * function list. Call parseBlock() (see below) and add the statements from the BlockNode to the 
	 * FunctionDefinitionNode’s linked list of StatementNode.
	 */
	boolean ParseFunction(ProgramNode programParse){
		Optional<Token> commaSlurp;
		Optional<Token> parameter;
		Optional<Token> FNodeCheck = tM.MatchAndRemove(Token.TokenType.FUNCTION);
		if(FNodeCheck.isEmpty()) { //Initial Function Check
			return false;
			
		} else { 
			FunctionDefinitionNode fdNodePF = new FunctionDefinitionNode();//should continue for the rest of the stuff
			Optional<Token> fNameOptional = tM.MatchAndRemove(Token.TokenType.WORD);
			if(fNameOptional.isEmpty()) {
				throw new IllegalArgumentException("No Expected Word after Function Token");
				}
			else { 
				Token fNameToken = fNameOptional.get();
				String functionName = fNameToken.getValue();
				fdNodePF.setFunctionName(functionName);
			} if(tM.MatchAndRemove(Token.TokenType.LPAREN).isEmpty()) {
				throw new IllegalArgumentException("Left Parentheses Expected Before Parameter");
			} else {
				parameter = tM.MatchAndRemove(Token.TokenType.WORD);
				fdNodePF.addParameter(parameter.get().getValue());
				commaSlurp = tM.MatchAndRemove(Token.TokenType.COMMA);
				if(commaSlurp.isPresent()) {
					while(commaSlurp.isPresent()) {
						parameter = tM.MatchAndRemove(Token.TokenType.WORD);
						fdNodePF.addParameter(parameter.get().getValue());
						commaSlurp = tM.MatchAndRemove(Token.TokenType.COMMA);
					}
				}  if(tM.MatchAndRemove(Token.TokenType.RPAREN).isEmpty()) {
					throw new IllegalArgumentException("Right Parentheses Expected After Parameter");
				}
		BlockNode bNodePF = ParseBlock();
		LinkedList<StatementNode> transferVal = bNodePF.getAllStatements();
		fdNodePF.addStatementList(transferVal);
		programParse.FunctionNodeAdd(fdNodePF);
			}	
		}
		return true;
	}
	
	boolean ParseAction(ProgramNode programParse) {
		boolean paFlag = false;
		Optional<Node> opNode;
		BlockNode paBlockNode;
		Optional<Token> bToken = tM.MatchAndRemove(Token.TokenType.BEGIN); //gotta do this for all 3 still
		if(bToken.isPresent()) { //set it up
			paBlockNode = ParseBlock();
			paFlag = true;
			programParse.beginNodeAdd(paBlockNode);
		} 
		Optional<Token> eToken = tM.MatchAndRemove(Token.TokenType.END);
		if(eToken.isPresent()) {
			paBlockNode = ParseBlock();
			paFlag = true;
			programParse.endNodeAdd(paBlockNode);
		}
		if(paFlag == false) {
			opNode = ParseOperation();
			paBlockNode = ParseBlock();
			programParse.otherNodeAdd(paBlockNode);
			
		}
		
		
		
		return true;
	}
		
	
	/*ParseBlock needs to handle either the case of a multi-line block or a single line block.
	 *  This is pretty easy – we can look for an open curly brace token. 
	 *  For single line, it should call a new Function: ParseStatement() and add the result of that to the BlockNode’s statement list. 
	 *   In either case, don’t forget to AcceptSeperators().
	 *   For multi-line, we need to call ParseStatement() repeatedly until it doesn’t return a statement,
	 *   adding the statements to the ParseBlock as we go. Then we need to check for the close curly brace.
	 */
	BlockNode ParseBlock() {
		BlockNode retVal = new BlockNode();
		Optional<Token> currToken = tM.MatchAndRemove(Token.TokenType.LBRACE);//Checks for the Left Brace
		AcceptSeparators(); //most likely a new line after the brace
		Optional<StatementNode> multiLineAdder;
		if(currToken.isEmpty()) {	//If No left brace, single line
			retVal.addStatement(ParseStatement().get()); //Add the single line to the statement list
			AcceptSeparators(); 
		} else if(currToken.isPresent()) { //if there is a Left brace, need multi line
			multiLineAdder = ParseStatement(); //do a initial ParseStatement
			AcceptSeparators();
			while(multiLineAdder.isPresent()) { //
				retVal.addStatement(multiLineAdder.get());
				multiLineAdder =ParseStatement();
				AcceptSeparators();
			}
			currToken = tM.MatchAndRemove(Token.TokenType.RBRACE); 
			if(currToken.isEmpty()) {
				throw new IllegalArgumentException("Right Brace Expected in ParseBlock()");
			}
		}	
		return retVal;
	}
	
	/*
	 *    ParseStatement() will try to parse each of the statement types, returning the first one that succeeds.
	 *    In English, this is something like “are you an IF? No, OK, are you a WHILE? No, OK, are you a …”
	 *    
	 *    HOW THIS WHOLE THING WORKS
	 *    
	 *    If(sky==blue){
	 *    addclouds;
	 *    }
	 *    
	 * 	  nameofStatment(CONDITIONSTUFF OR PARAMETER DO PARSEOPERATION EITHER WAY) {
	 * 		STATEMENTS
	 * 		STATEMENTS
	 * 		STATEMENTS
	 * 		}
	 * 
	 *    
	 */
	Optional<StatementNode> ParseStatement() {
		Optional<Token> currToken;
		StatementNode retVal;
		
		currToken = tM.MatchAndRemove(Token.TokenType.CONTINUE);
		if(currToken.isPresent()) {
			retVal = ParseContinue();
			return Optional.of(retVal);
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.BREAK);
		if(currToken.isPresent()) {
			retVal = ParseBreak();
			return Optional.of(retVal);
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.IF);
		if(currToken.isPresent()) {
			retVal = ParseIf();
			return Optional.of(retVal);
			
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.FOR);
		if(currToken.isPresent()) {
			
			currToken = tM.MatchAndRemove(Token.TokenType.LPAREN);
			if(currToken.isEmpty()) throw new IllegalArgumentException("parenthesis expected after FOR token (parseStatement())");
			else {
				Optional<Node> leftInput = ParseOperation();
				Optional<Token> crossroads = tM.Peek(0);
				if(crossroads.isEmpty()) {
					throw new IllegalArgumentException("more tokens expected in For Loop (ParseStatement())");
				} else if(crossroads.get().GetType() == Token.TokenType.IN) {
					retVal = ParseFor(leftInput);
					return Optional.of(retVal);
				} else {
					retVal = ParseForEach(leftInput);
					return Optional.of(retVal);
				}
			}
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.WHILE);
		if(currToken.isPresent()) {
			retVal = ParseWhile();
			return Optional.of(retVal);
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.DO);
		if(currToken.isPresent()) {
			retVal = ParseDoWhile();
			return Optional.of(retVal);
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.DELETE);
		if(currToken.isPresent()) {
			retVal = ParseDelete();
			return Optional.of(retVal);
		} 
		
		currToken = tM.MatchAndRemove(Token.TokenType.RETURN);
		if(currToken.isPresent()) {
			retVal = ParseReturn();
			return Optional.of(retVal);
		} 
		
		Optional<Node> finalCheck = ParseOperation();
		if(finalCheck.isEmpty()) {
			return Optional.empty();
		}
		Node finalCheckTrue = finalCheck.get();
		if(finalCheckTrue instanceof FunctionCallNode) {
			return Optional.of((FunctionCallNode) finalCheckTrue);
		} else if (finalCheckTrue instanceof AssignmentNode) {
			return Optional.of((AssignmentNode) finalCheckTrue);
		}
		
		
		return Optional.empty();
	}
	
	ContinueNode ParseContinue() {
		ContinueNode retVal = new ContinueNode(); //Just makes the blank node all you need
		return retVal;
	}
	
	BreakNode ParseBreak() {
		BreakNode retVal = new BreakNode(); //Blank Node
		return retVal;
	}
	
	IfNode ParseIf() {
		IfNode retVal;
		Optional<Token> currToken = tM.MatchAndRemove(Token.TokenType.LPAREN); //checks for the paren after IF
		if(currToken.isEmpty()) throw new IllegalArgumentException("expected LPAREN after IF token (ParseIf)"); 
		Optional<Node> condition = ParseOperation(); //inside the Parentheses
		currToken = tM.MatchAndRemove(Token.TokenType.RPAREN);
		if(currToken.isEmpty()) throw new IllegalArgumentException("expected RPAREN after IF token (ParseIf)");
		BlockNode ifNodeContents = ParseBlock(); //the braces
		retVal = new IfNode(condition.get(), ifNodeContents); //Creates the basic IfNode
		currToken = tM.MatchAndRemove(Token.TokenType.ELSE); //If the next token is Else, it can be Else or Else-if
		if(currToken.isPresent()) {
			currToken = tM.MatchAndRemove(Token.TokenType.IF); //Checking for Else-If
			if(currToken.isPresent()) {
				retVal.addNext(ParseIf()); //adding another IfToken to Next
				return retVal;
			} else {
				BlockNode elseNodeContents = ParseBlock(); //if it's just else just run another ParseBlock
				retVal.addNext(elseNodeContents); //add it to the IfNode
				return retVal;
			}
			
		} else {
			return retVal; //Returns the basic IfNode
		}
	}
	
	ForNode ParseFor(Optional<Node> leftInput) {
		ForNode retVal;
		Optional<Node> forConditionRight;
		Optional<Token> currToken;
		currToken = tM.MatchAndRemove(Token.TokenType.IN);
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("No IN Token present after detection in ParseStatement()");
		}
		forConditionRight = ParseOperation();
		currToken = tM.MatchAndRemove(Token.TokenType.RPAREN); //outside the Parentheses
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("RPAREN not present after expr (ParseFor())");
		}
		BlockNode insideFor = ParseBlock();
		retVal = new ForNode(leftInput.get(), forConditionRight.get(),  insideFor);
		return retVal;
	}
	
	ForEachNode ParseForEach(Optional<Node> leftInput) {
		ForEachNode retVal;
		Optional<Node> forConditionMiddle;
		Optional<Node> forConditionRight;
		Optional<Token> currToken;
		AcceptSeparators();
		forConditionMiddle = ParseOperation(); //x<10
		AcceptSeparators();
		forConditionRight = ParseOperation(); //x++
		AcceptSeparators();
		currToken = tM.MatchAndRemove(Token.TokenType.RPAREN); //outside the Parentheses
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("RPAREN not present after expr (ParseFor())");
		}
		BlockNode insideFor = ParseBlock();
		retVal = new ForEachNode(leftInput.get(), forConditionMiddle.get(), forConditionRight.get(), insideFor);
		return retVal;
		
	}
	
	DeleteNode ParseDelete() {
		DeleteNode retVal;
		Optional<Node> parameter = ParseLValue();
		retVal = new DeleteNode(parameter.get());
		return retVal;
		}
	
	WhileNode ParseWhile() {
		WhileNode retVal;
		Optional<Node> whileCondition;
		Optional<Token> currToken = tM.MatchAndRemove(Token.TokenType.LPAREN); //LPAREN after while
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("LPAREN not present after while token (ParseWhile())");
		} 
		whileCondition = ParseOperation(); //inside Parentheses
		currToken = tM.MatchAndRemove(Token.TokenType.RPAREN); //outside the Parentheses
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("RPAREN not present after expr (ParseWhile())");
		}
		BlockNode insideWhile = ParseBlock();
		retVal = new WhileNode(whileCondition.get(), insideWhile);
		return retVal;
	}
	
	DoWhileNode ParseDoWhile() {
		DoWhileNode retVal;
		Optional<Node> whileCondition;
		Optional<Token> currToken;
		BlockNode insideWhile = ParseBlock();
		currToken = tM.MatchAndRemove(Token.TokenType.LPAREN); //LPAREN after RBRACE
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("LPAREN not present after while (DoParseWhile())");
		} 
		whileCondition = ParseOperation(); //inside Parentheses
		currToken = tM.MatchAndRemove(Token.TokenType.RPAREN); //outside the Parentheses
		if(currToken.isEmpty()) {
			throw new IllegalArgumentException("RPAREN not present after expr (DoParseWhile())");
		}
		retVal = new DoWhileNode(whileCondition.get(), insideWhile);
		return retVal;
	}
	
	ReturnNode ParseReturn() {
		ReturnNode retVal;
		Optional<Node> returnStatement = ParseOperation();
		retVal = new ReturnNode(returnStatement.get());
		return retVal;
	}
	
	
	public Optional<Node> ParseOperation() { //1
		Optional<Node> retVal = ParseAssignment();
		return retVal;
	}
	
	
	
	Optional<Node> ParseAssignment() { //2 //NOTE LVALUE MEANS YOU SKIP STRAIGHT TO IT 
		 Optional<Node> parseAssignLeft = ParseTernary();
		 Optional<Node> parseAssignRight;
		 Optional<Node> retVal;
		 Optional<Node> opNodeRetVal;
		 Optional<Token> parseAssignToken = tM.MatchAndRemove(Token.TokenType.EXPONENTEQUALS);
		 if(parseAssignToken.isPresent()) {
			parseAssignRight = ParseAssignment();
			opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.EXPONENT)) ;
			retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
			return retVal;
		 } 
		 
		 parseAssignToken = tM.MatchAndRemove(Token.TokenType.MODULOEQUALS);
		 if(parseAssignToken.isPresent()) {
			parseAssignRight = ParseAssignment();
			opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.MODULO)) ;
			retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
			return retVal;
		 }
		 
		 parseAssignToken = tM.MatchAndRemove(Token.TokenType.TIMESEQUALS);
		 if(parseAssignToken.isPresent()) {
			parseAssignRight = ParseAssignment();
			opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.MULTIPLY)) ;
			retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
			return retVal;
		 }
		 
		 parseAssignToken = tM.MatchAndRemove(Token.TokenType.DIVIDEEQUALS);
		 if(parseAssignToken.isPresent()) {
			parseAssignRight = ParseAssignment();
			opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.DIVIDE)) ;
			retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
			return retVal;
		 }
		 
		 parseAssignToken = tM.MatchAndRemove(Token.TokenType.PLUSEQUALS);
		 if(parseAssignToken.isPresent()) {
			parseAssignRight = ParseAssignment();
			opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.ADD)) ;
			retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
			return retVal;
		 }
		 
		 parseAssignToken = tM.MatchAndRemove(Token.TokenType.MINUSEQUALS);
		 if(parseAssignToken.isPresent()) {
			parseAssignRight = ParseAssignment();
			opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.SUBTRACT)) ;
			retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
			return retVal;
		 }
		 
		 parseAssignToken = tM.MatchAndRemove(Token.TokenType.EQUALS);
		 if(parseAssignToken.isPresent()) {
				parseAssignRight = ParseAssignment();
				opNodeRetVal = Optional.of(new OperationNode(parseAssignLeft.get(), parseAssignRight, OperationNode.Operations.EQ)) ;
				retVal = Optional.of(new AssignmentNode(parseAssignLeft.get(), opNodeRetVal.get()));
				return retVal;
			 }
		 
		 return parseAssignLeft;
		 
	 }
	//Ternary gets an expression, but the next token is not ?, so it returns the expression.  That’s it.
	Optional<Node> ParseTernary() { //3 Didn't build Ternary Node Yet
		Optional<Node> parseTernLeft = ParseOr();
		Optional<Node> parseTernTrue;
		Optional<Node> parseTernFalse;
		Optional<Token> currToken;
		do {
			 currToken = tM.MatchAndRemove(Token.TokenType.QUESTIONMARK);
			 if(currToken.isPresent()) {
				 parseTernTrue = ParseOr();
				 currToken = tM.MatchAndRemove(Token.TokenType.COLON);
				 if(currToken.isPresent()) {
					 parseTernFalse = ParseOr();
					 parseTernLeft = Optional.of(new TernaryNode(parseTernLeft.get(), parseTernTrue.get(), parseTernFalse.get()));
				 } else throw new IllegalArgumentException("No colon found separating true and false case in ParseTernary()");
				
			 }
			 if(currToken.isEmpty()) {
				 return parseTernLeft; 
			 } 	 
		 }while(true);
	}
	
	Optional<Node> ParseOr() { //4
		 Optional<Node> parseOrLeft = ParseAnd();
		 Optional<Node> parseOrRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.OROR);
			 if(currToken.isPresent()) {
				 OperationNode.Operations operative1 = OperationNode.Operations.OR;
				 parseOrRight = ParseAnd();
				 parseOrLeft = Optional.of(new OperationNode(parseOrLeft.get(), parseOrRight, operative1));
				 }
			 if(currToken.isEmpty()) {
				 return parseOrLeft; 
			 } 	 
		 }while(true);
	 }
 
	Optional<Node> ParseAnd() { //5
		 Optional<Node> parseAndLeft = ParseArraymembership();
		 Optional<Node> parseAndRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.ANDAND);
			 if(currToken.isPresent()) {
				 OperationNode.Operations operative1 = OperationNode.Operations.AND;
				 parseAndRight = ParseArraymembership();
				 parseAndLeft = Optional.of(new OperationNode(parseAndLeft.get(), parseAndRight, operative1));
				 }
			 if(currToken.isEmpty()) {
				 return parseAndLeft; 
			 } 	 
		 }while(true);
	 }
 
	 Optional<Node> ParseArraymembership() { //6
		 Optional<Node> parseArrLeft = ParseMatch();
		 if(parseArrLeft.isEmpty()) return parseArrLeft;
		 Optional<Token> currToken;
		 currToken = tM.MatchAndRemove(Token.TokenType.IN);
		 if(currToken.isPresent()) {
			 currToken = tM.MatchAndRemove(Token.TokenType.WORD);
			 
			 if(currToken.isEmpty()) {
				 throw new IllegalArgumentException("Word Token Expected after expr in ParseArraymembership");
			 }
			 String trueVal = currToken.get().getValue();
			var parseArrInterior = new VariableReferenceNode(trueVal);
				OperationNode.Operations operative1 = OperationNode.Operations.IN;
			 parseArrLeft = Optional.of(new OperationNode(parseArrLeft.get(), Optional.of(parseArrInterior), operative1));
		 } 
		return parseArrLeft;
	 }
	 Optional<Node> ParseMatch() { //7
		 Optional<Node> parseMatchLeft = ParseBoolean();
		 Optional<Node> parseMatchRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.MATCH);
			 if(currToken.isPresent()) {
				 OperationNode.Operations operative1 = OperationNode.Operations.MATCH;
				 parseMatchRight = ParseBoolean();
				 parseMatchLeft = Optional.of(new OperationNode(parseMatchLeft.get(), parseMatchRight, operative1));
				 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.DOESNTMATCH);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative2 = OperationNode.Operations.NOTMATCH;
					 parseMatchRight = ParseBoolean();
					 parseMatchLeft = Optional.of(new OperationNode(parseMatchLeft.get(), parseMatchRight, operative2));
				}
			 }
			 if(currToken.isEmpty()) {
				 return parseMatchLeft; 
			 } 
			
			 
	
				 
		 }while(true);
	 
	 }
	 
	
	
	 
	 Optional<Node> ParseBoolean() { //8
		 Optional<Node> parseBoolLeft = ParseConcatenation();
		 Optional<Node> parseBoolRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.LESSTHAN);
			 if(currToken.isPresent()) {
				 OperationNode.Operations operative1 = OperationNode.Operations.LT;
				 parseBoolRight = ParseConcatenation();
				 parseBoolLeft = Optional.of(new OperationNode(parseBoolLeft.get(), parseBoolRight, operative1));
				 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.LESSTHANEQUALS);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative2 = OperationNode.Operations.LE;
					 parseBoolRight = ParseConcatenation();
					 parseBoolLeft = Optional.of(new OperationNode(parseBoolLeft.get(), parseBoolRight, operative2));
				}
			 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.DOESNTEQUALS);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative3 = OperationNode.Operations.NE;
					 parseBoolRight = ParseConcatenation();
					 parseBoolLeft = Optional.of(new OperationNode(parseBoolLeft.get(), parseBoolRight, operative3));
				}
			 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.EQUALSEQUALS);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative4 = OperationNode.Operations.EQ;
					 parseBoolRight = ParseConcatenation();
					 parseBoolLeft = Optional.of(new OperationNode(parseBoolLeft.get(), parseBoolRight, operative4));
				}
			 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.GREATERTHAN);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative5 = OperationNode.Operations.GT;
					 parseBoolRight = ParseConcatenation();
					 parseBoolLeft = Optional.of(new OperationNode(parseBoolLeft.get(), parseBoolRight, operative5));
				}
			 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.GREATERTHANEQUALS);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative6 = OperationNode.Operations.GE;
					 parseBoolRight = ParseConcatenation();
					 parseBoolLeft = Optional.of(new OperationNode(parseBoolLeft.get(), parseBoolRight, operative6));
				}
			 }
			 if(currToken.isEmpty()) {
				 return parseBoolLeft; 
			 } 
			
			 
	
				 
		 }while(true);
	 }
	 
	 Optional<Node> ParseConcatenation() { //9
		 Optional<Node> parseConcatLeft = ParseTerm();
		 Optional<Node> parseConcatRight;
		 do {
			 parseConcatRight = ParseTerm();
			 if(parseConcatRight.isEmpty()) {
				 return parseConcatLeft;
			 }
			 parseConcatLeft =Optional.of(new OperationNode(parseConcatLeft.get(), 
					 parseConcatRight, OperationNode.Operations.CONCATENATION)); 
			 
		 } while(true);
			
	 }
	 
	 Optional<Node> ParseTerm() { //10 // put all sections into a do while
		 Optional<Node> parseTermLeft = ParseFactor();
		 Optional<Node> parseTermRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.PLUS);
			 if(currToken.isPresent()) {
				 OperationNode.Operations operative1 = OperationNode.Operations.ADD;
				 parseTermRight = ParseFactor();
				 parseTermLeft = Optional.of(new OperationNode(parseTermLeft.get(), parseTermRight, operative1));
				 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.MINUS);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative2 = OperationNode.Operations.SUBTRACT;
					 parseTermRight = ParseFactor();
					 parseTermLeft = Optional.of(new OperationNode(parseTermLeft.get(), parseTermRight, operative2));
				}
			 }
			 if(currToken.isEmpty()) {
				 return parseTermLeft; 
			 } 
			
			 
	
				 
		 }while(true);
	 }
		 
	 
	 Optional<Node> ParseFactor() { //11
		 Optional<Node> parseFactLeft = ParseExponent();
		 Optional<Node> parseFactRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.TIMES);
			 if(currToken.isPresent()) {
				 OperationNode.Operations operative1 = OperationNode.Operations.MULTIPLY;
				 parseFactRight = ParseExponent();
				 parseFactLeft = Optional.of(new OperationNode(parseFactLeft.get(), parseFactRight, operative1));
				 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.SLASH);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative2 = OperationNode.Operations.DIVIDE;
					 parseFactRight = ParseExponent();
					 parseFactLeft = Optional.of(new OperationNode(parseFactLeft.get(), parseFactRight, operative2));
				}
			 }
			 if(currToken.isEmpty()) {
				 currToken = tM.MatchAndRemove(Token.TokenType.MODULO);
				 if(currToken.isPresent()) {
					 OperationNode.Operations operative3 = OperationNode.Operations.MODULO;
					 parseFactRight = ParseExponent();
					 parseFactLeft = Optional.of(new OperationNode(parseFactLeft.get(), parseFactRight, operative3));
				}
			 }
			 if(currToken.isEmpty()) {
				 return parseFactLeft; 
			 } 
			
			 
	
				 
		 }while(true);
	 }
	 
	 //expr ^ expr Exponentiation Right
	 Optional<Node> ParseExponent() { //12
		 
		 Optional<Node> parseExLeft = ParsePostIncDec();
		 Optional<Node> parseExRight;
		 Optional<Token> currToken;
		 
		 do {
			 currToken = tM.MatchAndRemove(Token.TokenType.EXPONENT);
			 if(currToken.isPresent()) {
				 
				 OperationNode.Operations operative1 = OperationNode.Operations.EXPONENT;
				 parseExRight = ParseExponent();
				parseExLeft = Optional.of(new OperationNode(parseExLeft.get(), parseExRight, operative1)); 
				
	
			 }
			 
			 
			 if(currToken.isEmpty()) {
				 return parseExLeft; 
			 } 
				 
		 }while(true);
	 }
	 
	//ParseBottomLevel() INC  Operation(result of ParseBottomLevel, POSTINC)
		//ParseBottomLevel() DEC  Operation(result of ParseBottomLevel, POSTDEC)
		//else return ParseBottomLevel().
	 //TODO MAKE THIS ASSINGMENTNODES
	 Optional<Node> ParsePostIncDec() { //13
		 Optional<Node> postIncDecLeft = ParseBottomLevel();
		 Optional<Node> retValRight;
		 Optional<Node> retVal;
		 Optional<Token> postIncDecToken; 
		 postIncDecToken = tM.MatchAndRemove(Token.TokenType.PLUSPLUS);
		 if(postIncDecToken.isPresent()) {
			 retValRight = Optional.of(new OperationNode(postIncDecLeft.get(), OperationNode.Operations.POSTINC));
			 retVal = Optional.of(new AssignmentNode(postIncDecLeft.get(), retValRight.get()));
			 return retVal;
		 } 
		 postIncDecToken = tM.MatchAndRemove(Token.TokenType.MINUSMINUS);
		 if(postIncDecToken.isPresent()) {
			 retValRight = Optional.of(new OperationNode(postIncDecLeft.get(), OperationNode.Operations.POSTDEC));
			 retVal = Optional.of(new AssignmentNode(postIncDecLeft.get(), retValRight.get()));
			 return retVal;
		 } 
		 
		 return postIncDecLeft; 
	 }
	
	 

	
	 Optional<Node> ParseBottomLevel() { //14
		 Optional<Token> tokenHolder;
		 Optional<Node> retVal;
		 Optional<Node> retValIncDec;
		 Optional<Node> parseOpResult;
		 Token trueToken;
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.STRINGLITERAL);
		 if(tokenHolder.isPresent()) {
			trueToken = tokenHolder.get();
			String strLiteral = trueToken.getValue();
			retVal = Optional.of(new ConstantNode(strLiteral));
			return retVal;
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.NUMBER);
		 if(tokenHolder.isPresent()) {
			 trueToken = tokenHolder.get();
			 String number = trueToken.getValue();
			 retVal = Optional.of(new ConstantNode(number));
			 return retVal;
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.PATTERN);
		 if(tokenHolder.isPresent()) {
			 trueToken = tokenHolder.get();
			 String pattern = trueToken.getValue();
			 retVal = Optional.of(new PatternNode(pattern));
			 return retVal;
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.LPAREN);
		 if(tokenHolder.isPresent()) {
			parseOpResult = ParseOperation();
			tM.MatchAndRemove(Token.TokenType.RPAREN);
			return parseOpResult;
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.EXCLAMATION);
		 if(tokenHolder.isPresent()) {
			 parseOpResult = ParseOperation();
			 retVal = Optional.of(new OperationNode(parseOpResult.get(), OperationNode.Operations.NOT));
			 return retVal;
			
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.MINUS);
		 if(tokenHolder.isPresent()) {
			 parseOpResult = ParseOperation();
			 retVal = Optional.of(new OperationNode(parseOpResult.get(), OperationNode.Operations.UNARYNEG));
			 return retVal;
			 
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.PLUS);
		 if(tokenHolder.isPresent()) {
			 parseOpResult = ParseOperation();
			 retVal = Optional.of(new OperationNode(parseOpResult.get(), OperationNode.Operations.UNARYPOS));
			 return retVal;
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.PLUSPLUS);
		 if(tokenHolder.isPresent()) {
			 parseOpResult = ParseOperation();
			 retValIncDec = Optional.of(new OperationNode(parseOpResult.get(), OperationNode.Operations.PREINC));
			 retVal = Optional.of(new AssignmentNode(parseOpResult.get(), retValIncDec.get()));
			 return retVal;
		 }
		 tokenHolder = tM.MatchAndRemove(Token.TokenType.MINUSMINUS);
		 if(tokenHolder.isPresent()) {
			 parseOpResult = ParseOperation();
			 retValIncDec = Optional.of(new OperationNode(parseOpResult.get(), OperationNode.Operations.PREDEC));
			 retVal = Optional.of(new AssignmentNode(parseOpResult.get(), retValIncDec.get()));
			 return retVal;
		 }
		 
		 Optional<Token> functionCallCheck = tM.Peek(1);
		 if(functionCallCheck.isPresent()) {
			 if(functionCallCheck.get().GetType() == Token.TokenType.LPAREN) {
				 Optional<Token> functionCalltH = tM.MatchAndRemove(Token.TokenType.GETLINE);
				 if(functionCalltH.isPresent()) {
					return ParseFunctionCall(functionCalltH);
				 }
				 functionCalltH = tM.MatchAndRemove(Token.TokenType.PRINT);
				 if(functionCalltH.isPresent()) {
					return ParseFunctionCall(functionCalltH);
				 }
				 functionCalltH = tM.MatchAndRemove(Token.TokenType.PRINTF);
				 if(functionCalltH.isPresent()) {
					return ParseFunctionCall(functionCalltH);
				 }
				 functionCalltH = tM.MatchAndRemove(Token.TokenType.EXIT);
				 if(functionCalltH.isPresent()) {
					return ParseFunctionCall(functionCalltH);
				 }
				 functionCalltH = tM.MatchAndRemove(Token.TokenType.NEXTFILE);
				 if(functionCalltH.isPresent()) {
					return ParseFunctionCall(functionCalltH);
				 }
				 functionCalltH = tM.MatchAndRemove(Token.TokenType.NEXT);
				 if(functionCalltH.isPresent()) {
					return ParseFunctionCall(functionCalltH);
				 } else {
					
					 Optional<Node> functionCallResult = ParseFunctionCall(Optional.empty());
					 return functionCallResult;
				 }
			 }
		 }
		 
		 Optional<Token> functionCalltH = tM.MatchAndRemove(Token.TokenType.GETLINE);
		 if(functionCalltH.isPresent()) {
			return ParseFunctionCall(functionCalltH);
		 }
		 functionCalltH = tM.MatchAndRemove(Token.TokenType.PRINT);
		 if(functionCalltH.isPresent()) {
			return ParseFunctionCall(functionCalltH);
		 }
		 functionCalltH = tM.MatchAndRemove(Token.TokenType.PRINTF);
		 if(functionCalltH.isPresent()) {
			return ParseFunctionCall(functionCalltH);
		 }
		 functionCalltH = tM.MatchAndRemove(Token.TokenType.EXIT);
		 if(functionCalltH.isPresent()) {
			return ParseFunctionCall(functionCalltH);
		 }
		 functionCalltH = tM.MatchAndRemove(Token.TokenType.NEXTFILE);
		 if(functionCalltH.isPresent()) {
			return ParseFunctionCall(functionCalltH);
		 }
		 functionCalltH = tM.MatchAndRemove(Token.TokenType.NEXT);
		 if(functionCalltH.isPresent()) {
			return ParseFunctionCall(functionCalltH);
		 }
		 
		 
		 
		 
		return ParseLValue();
	}
	 
	 Optional<Node> ParseFunctionCall(Optional<Token> input) {
			Optional<Node> fcallName = Optional.empty();
			String funcNameTransfer = "";
			boolean flag = false;
			FunctionCallNode retVal;
			if(input.isEmpty()) {
				fcallName = ParseLValue();
			} else if(input.isPresent()) {
				if(input.get().GetType() == Token.TokenType.GETLINE) {
					funcNameTransfer = "getline";
					fcallName = Optional.of(new VariableReferenceNode(funcNameTransfer));
				} else if(input.get().GetType() == Token.TokenType.PRINT) {
					funcNameTransfer = "print";
					fcallName = Optional.of(new VariableReferenceNode(funcNameTransfer));
				}  else if(input.get().GetType() == Token.TokenType.PRINTF) {
					funcNameTransfer = "printf";
					fcallName = Optional.of(new VariableReferenceNode(funcNameTransfer));
				}  else if(input.get().GetType() == Token.TokenType.EXIT) {
					funcNameTransfer = "exit";
					fcallName = Optional.of(new VariableReferenceNode(funcNameTransfer));
				}  else if(input.get().GetType() == Token.TokenType.NEXTFILE) {
					funcNameTransfer = "nextFile";
					fcallName = Optional.of(new VariableReferenceNode(funcNameTransfer));
				} else if(input.get().GetType() == Token.TokenType.NEXT) {
					funcNameTransfer = "next";
					fcallName = Optional.of(new VariableReferenceNode(funcNameTransfer));
				} 
			}
				if(fcallName.isEmpty()) throw new IllegalArgumentException("ParseFunctionCall unrecognized Function Name");
				retVal = new FunctionCallNode(fcallName.get());
				if(tM.MatchAndRemove(Token.TokenType.LPAREN).isPresent()) {
					flag = true;
				}
				Optional<Node> paramLooper = ParseOperation(); //make comma thing simpler (call parseOperation, if theres a comma do a loop)
				retVal.AddParameter(paramLooper.get());
				if(tM.Peek(0).get().GetType() == Token.TokenType.COMMA) {
					while(tM.Peek(0).get().GetType() == Token.TokenType.COMMA) {
						tM.MatchAndRemove(Token.TokenType.COMMA);
						paramLooper = ParseOperation();
						retVal.AddParameter(paramLooper.get());
					}
				}
				if(flag == true) {
					if(tM.MatchAndRemove(Token.TokenType.RPAREN).isEmpty()) {
						throw new IllegalArgumentException("Right Parentheses Expected After Parameter");
					}
				}
		return Optional.of(retVal);				
	}
	
	Optional<Node> ParseLValue() { //15
		Optional<Node> retVal;
		Optional<Token> tokenHolder;
		Optional<Node> parseOpInterior;
		Optional<Node> parseBLInterior;
		OperationNode.Operations type;
		String name;
		tokenHolder = tM.MatchAndRemove(Token.TokenType.DOLLARSIGN);
		if(tokenHolder.isPresent()) {
			type = OperationNode.Operations.DOLLAR;
			parseBLInterior = ParseBottomLevel();
			retVal = Optional.of( new OperationNode(parseBLInterior.get(), type));
			return retVal;
		} 
		tokenHolder = tM.MatchAndRemove(Token.TokenType.WORD);
		if (tokenHolder.isPresent()) {
			if(tM.MatchAndRemove(Token.TokenType.LBRACKET).isPresent()) {
				parseOpInterior = ParseOperation();
				if(tM.MatchAndRemove(Token.TokenType.RBRACKET).isPresent()) {
					name = tokenHolder.get().getValue();
					retVal = Optional.of(new VariableReferenceNode(name, parseOpInterior));
					return retVal;
				} else {
					throw new IllegalArgumentException("Right Bracket Expected ParseLValue");
				}
				
			} else { 
				
				name = tokenHolder.get().getValue();
				VariableReferenceNode retValpreOp = new VariableReferenceNode(name);
				retVal =  Optional.of(retValpreOp);
				return retVal;
			}
		}
		
		return Optional.empty();
	}
}

