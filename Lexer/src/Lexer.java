import java.util.HashMap;
import java.util.LinkedList;


public class Lexer {
	private StringHandler sH;
	private int lineNum;
	private int charNum;
	private LinkedList<Token> tokens;
	HashMap<String, Token.TokenType> wordHash;
	HashMap<String, Token.TokenType> dualSymbolHash;
	HashMap<String, Token.TokenType> singleSymbolHash;
	
	Lexer(String content) {
		sH = new StringHandler(content);
		lineNum = 1;
		charNum = 1;
		tokens = new LinkedList<>();
		HashMap();
	}
	
	void HashMap() {
		wordHash = new HashMap<>();
		dualSymbolHash = new HashMap<>();
		singleSymbolHash = new HashMap<>();
		
		wordHash.put("", Token.TokenType.WORD);
		wordHash.put("while", Token.TokenType.WHILE);
		wordHash.put("if", Token.TokenType.IF);
		wordHash.put("do", Token.TokenType.DO);
		wordHash.put("for", Token.TokenType.FOR);
		wordHash.put("break", Token.TokenType.BREAK);
		wordHash.put("continue", Token.TokenType.CONTINUE);
		wordHash.put("return", Token.TokenType.RETURN);
		wordHash.put("BEGIN", Token.TokenType.BEGIN);
		wordHash.put("END", Token.TokenType.END);
		wordHash.put("print", Token.TokenType.PRINT);
		wordHash.put("printf", Token.TokenType.PRINTF);
		wordHash.put("next", Token.TokenType.NEXT);
		wordHash.put("in", Token.TokenType.IN);
		wordHash.put("delete", Token.TokenType.DELETE);
		wordHash.put("getline", Token.TokenType.GETLINE);
		wordHash.put("exit", Token.TokenType.EXIT);
		wordHash.put("nextfile", Token.TokenType.NEXTFILE);
		wordHash.put("function", Token.TokenType.FUNCTION);
		wordHash.put("else", Token.TokenType.ELSE);
		
		dualSymbolHash.put(">=", Token.TokenType.GREATERTHANEQUALS);
		dualSymbolHash.put("++", Token.TokenType.PLUSPLUS);
		dualSymbolHash.put("--", Token.TokenType.MINUSMINUS);
		dualSymbolHash.put("<=", Token.TokenType.LESSTHANEQUALS);
		dualSymbolHash.put("==", Token.TokenType.EQUALSEQUALS);
		dualSymbolHash.put("!=", Token.TokenType.DOESNTEQUALS);
		dualSymbolHash.put("^=", Token.TokenType.EXPONENTEQUALS);
		dualSymbolHash.put("%=", Token.TokenType.MODULOEQUALS);
		dualSymbolHash.put("*=", Token.TokenType.TIMESEQUALS);
		dualSymbolHash.put("/=", Token.TokenType.DIVIDEEQUALS);
		dualSymbolHash.put("+=", Token.TokenType.PLUSEQUALS);
		dualSymbolHash.put("-=", Token.TokenType.MINUSEQUALS);
		dualSymbolHash.put("!~", Token.TokenType.DOESNTMATCH);
		dualSymbolHash.put("&&", Token.TokenType.ANDAND);
		dualSymbolHash.put(">>", Token.TokenType.APPEND);
		dualSymbolHash.put("||", Token.TokenType.OROR);
		
		singleSymbolHash.put("{", Token.TokenType.LBRACE);
		singleSymbolHash.put("}", Token.TokenType.RBRACE);
		singleSymbolHash.put("[", Token.TokenType.LBRACKET);
		singleSymbolHash.put("]", Token.TokenType.RBRACKET);
		singleSymbolHash.put("(", Token.TokenType.LPAREN);
		singleSymbolHash.put(")", Token.TokenType.RPAREN);
		singleSymbolHash.put("$", Token.TokenType.DOLLARSIGN);
		singleSymbolHash.put("~", Token.TokenType.MATCH);
		singleSymbolHash.put("=", Token.TokenType.EQUALS);
		singleSymbolHash.put("<", Token.TokenType.LESSTHAN);
		singleSymbolHash.put(">", Token.TokenType.GREATERTHAN);
		singleSymbolHash.put("!", Token.TokenType.EXCLAMATION);
		singleSymbolHash.put("+", Token.TokenType.PLUS);
		singleSymbolHash.put("^", Token.TokenType.EXPONENT);
		singleSymbolHash.put("-", Token.TokenType.MINUS);
		singleSymbolHash.put("?", Token.TokenType.QUESTIONMARK);
		singleSymbolHash.put(":", Token.TokenType.COLON);
		singleSymbolHash.put("*", Token.TokenType.TIMES);
		singleSymbolHash.put("/", Token.TokenType.SLASH);
		singleSymbolHash.put("%", Token.TokenType.MODULO);
		singleSymbolHash.put("|", Token.TokenType.SINGLEOR);
		singleSymbolHash.put(",", Token.TokenType.COMMA);
		singleSymbolHash.put(";", Token.TokenType.SEPARATOR);
		
	}
	
	LinkedList<Token> Lex() {
		boolean skyIsBlue = true;
		while(sH.isDone() == false) {
			char currChar = sH.peek(0);
			if(Character.isWhitespace(currChar)) {
				sH.swallow(1);
			}
			
			if(currChar == '\n') {
				tokens.add(new Token(Token.TokenType.SEPARATOR, lineNum, charNum));
				lineNum++;
				charNum = 0;
			}
			else if(currChar == '\r') {
				//DO Nothing
			} else if (Character.isLetter(currChar)) {
				tokens.add(ProcessWord());	
				
			} else if (Character.isDigit(currChar))  {
				tokens.add(ProcessNumber());
				
			} else if(currChar == '#') {
				tokens.add(ProcessComments());
				
			} else if(currChar == '"') {
				tokens.add(HandleStringLiteral());
				
			} else if (currChar == '`') {
				tokens.add(HandlePattern());
				
			} else if (currChar == '\\') {
				//DO Nothing
			} else if(skyIsBlue) {
				Token retVal = ProcessSymbol();
				
				if(retVal != null) {
					tokens.add(retVal);
				}
				
			} else {
				throw new IllegalArgumentException("Unrecognized character: " + currChar);
			}
			
		}
		Token endCap = new Token(Token.TokenType.SEPARATOR, lineNum, charNum);
		tokens.add(endCap);
		return tokens;
	}
	
	 Token ProcessWord() {
		 int startLine = lineNum;
		 int startChar = charNum;
		 String value = "";
	
		 while(sH.isDone() == false && Character.isLetterOrDigit(sH.peek(0)) == true || sH.peek(0) == '_' ) 
		 {
			value = value + sH.getChar();
			 charNum++;
		 }
		 if(wordHash.containsKey(value)) {
			Token.TokenType currType = wordHash.get(value);
			 return new Token(currType, startLine, startChar);
		 }
		 
		 return new Token(Token.TokenType.WORD, startLine, startChar, value) ;
	 }
	 
	 Token ProcessNumber() {
		 int startLine = lineNum;
		 int startChar = charNum;
		 boolean foundPoint = false;
		 String value = "";
		 
		 while(sH.isDone() == false && Character.isDigit(sH.peek(0)) || sH.peek(0) == '.' ) {
			 char c = sH.getChar();
			 value = value + c;
			 
			 if(c == '.' && foundPoint == true) throw new IllegalArgumentException("Two Decimals");
			 else if (c == '.') { foundPoint = true;
			 charNum++;
			 }
		 }
		 
		 return new Token(Token.TokenType.NUMBER, startLine, startChar, value);
	 }
	 
	 Token ProcessComments() {
		 int startLine = lineNum;
		 int startChar = charNum;
		 
		 char valCheck = '*';
		 while(valCheck != '\n' && sH.peek(0) != '\0') {
			sH.getChar();
			charNum++;
			valCheck = sH.peek(0);
			}
			lineNum++;
			charNum = 0;
			return new Token(Token.TokenType.SEPARATOR, startLine, startChar);
	 }
	 
	 Token HandleStringLiteral() {
		 int startLine = lineNum;
		 int startChar = charNum;
		 sH.swallow(1);
		 charNum++;
		 char currCharSL = sH.peek(0);
		 String retValString = "";
		 while(currCharSL != '"') {
			 if(currCharSL == '\\') {
				 currCharSL = sH.peek(0);
					if(currCharSL == '"') {
						retValString = retValString + sH.getChar();
						charNum++;
						}
						sH.getChar();
					}
			 retValString = retValString + sH.getChar();
			 charNum++;
			 currCharSL = sH.peek(0);
				 }	
		 sH.swallow(1);
	
		 return new Token(Token.TokenType.STRINGLITERAL, startLine, startChar, retValString);
	 }
	
	 
	 Token HandlePattern() {
		 int startLine = lineNum;
		 int startChar = charNum;
		 sH.swallow(1);
		 char currCharSL = sH.peek(0);
		 String retValString = "";
		 while(currCharSL != '`') {
			 retValString = retValString + sH.getChar();
			 charNum++;
			 currCharSL = sH.peek(0);
			 
			
		 }
		 sH.swallow(1);
		 
		 return new Token(Token.TokenType.PATTERN, startLine, startChar, retValString);
	 }
	 
	 Token ProcessSymbol() {
		 int startLine = lineNum;
		 int startChar = charNum;
		 String doubleChecker = sH.peekString(1);
		 String singleChecker = sH.peekString(0);
		 Token.TokenType currType;
		 if(dualSymbolHash.containsKey(doubleChecker)) {
			 currType  = dualSymbolHash.get(doubleChecker);
			 sH.swallow(2);
			 charNum += 2;
			 return new Token(currType, startLine, startChar );
		 } else if(singleSymbolHash.containsKey(singleChecker)) {
			 currType = singleSymbolHash.get(singleChecker);
			 sH.swallow(1);
			 charNum++;
			 return new Token(currType, startLine, startChar );
		 } else {
			 return null;
		 }
		 
		 
	 }
	 //Personal accessor i use
	 LinkedList<Token> AccessTokens() {
		 return tokens;
	 }
}
