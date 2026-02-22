
public class Token {
	
	enum TokenType { WORD, NUMBER, SEPARATOR, 
		WHILE, IF, DO, FOR, BREAK, CONTINUE,
		ELSE, RETURN, BEGIN, END, PRINT, PRINTF, NEXT,
		IN, DELETE, GETLINE, EXIT, NEXTFILE, FUNCTION,
		
		STRINGLITERAL , PATTERN,
		
		GREATERTHANEQUALS, PLUSPLUS, MINUSMINUS, LESSTHANEQUALS, 
		EQUALSEQUALS, DOESNTEQUALS, EXPONENTEQUALS, MODULOEQUALS, TIMESEQUALS, 
		DIVIDEEQUALS, PLUSEQUALS, MINUSEQUALS, DOESNTMATCH, ANDAND, 
		APPEND, OROR,
		
		LBRACE, RBRACE, LBRACKET, RBRACKET, LPAREN, RPAREN, 
		DOLLARSIGN, MATCH, EQUALS, LESSTHAN, GREATERTHAN, EXCLAMATION, PLUS,
		EXPONENT, MINUS, QUESTIONMARK, COLON,
		TIMES, SLASH, MODULO, SEMICOLON, NEWLINE, SINGLEOR, COMMA
		}
	
	private TokenType type;
	private int lineNum = 1;
	private int charNum = 1;
	private String value;
	
	 Token(TokenType type , int lineNum, int charNum) {
		this.type = type;
		this.lineNum = lineNum;
		this.charNum = charNum;
		this.value = "";
	}
	
	 Token(TokenType type , int lineNum, int charNum, String value) {
		this.type = type;
		this.lineNum = lineNum;
		this.charNum = charNum;
		this.value = value;
	 }
	 
	 public TokenType GetType() {
		 return type;
	  }
	 
	 public void RemovingaWarning() {
		 lineNum = charNum;
		 charNum = lineNum;
		 //WILL NEVER BE RAN, JUST USED BECAUSE they had a warning
	 }
	 
	 public String getValue() {
		 return value;
	 }
	
	@Override
	public String toString() {
		if(value.isEmpty()) {
			return type.toString();
		}
		
	return type + "(" + value + ")";

	}	
	
}
