import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.Optional;

import org.junit.Assert;
import org.junit.Test;

public class ParseUnitTests { 
	/*
	 * BEGIN {
    while ((c = getopt(ARGC, ARGV, "ce:svil")) != -1) {
        if (c == "c")
            count_only++
        else if (c == "s")
            no_print++
        else if (c == "v")
            invert++
        else if (c == "i")
            IGNORECASE = 1
        else if (c == "l")
            filenames_only++
        else if (c == "e")
            pattern = Optarg
        else
            usage()
    }
	 */
	@Test
	public void Parser1Test1() throws IOException {
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Parser 1 Test 1.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		LinkedList<Token> lexedClone = new LinkedList<Token>();
		for(int i=0; i<lexed.size(); i++) {
			lexedClone.add(lexed.get(i));
		}
		TokenManager tester = new TokenManager(lexedClone);
		
		//Assert.assertEquals(lexed.get(0).GetType(), Token.TokenType.BEGIN);
		//BEGIN {
		Assert.assertEquals(lexed.get(0) ,tester.MatchAndRemove(Token.TokenType.BEGIN).get() );
		Assert.assertEquals(lexed.get(1) ,tester.MatchAndRemove(Token.TokenType.LBRACE).get() );
		Assert.assertEquals(lexed.get(2) ,tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );
		//while ((c = getopt(ARGC, ARGV, "ce:svil")) != -1) {
		Assert.assertEquals(lexed.get(3) ,tester.MatchAndRemove(Token.TokenType.WHILE).get() );
		Assert.assertEquals(lexed.get(4) ,tester.MatchAndRemove(Token.TokenType.LPAREN).get() );
		Assert.assertEquals(lexed.get(5) ,tester.MatchAndRemove(Token.TokenType.LPAREN).get() );
		Assert.assertEquals(lexed.get(6) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(7) ,tester.MatchAndRemove(Token.TokenType.EQUALS).get() );
		Assert.assertEquals(lexed.get(8) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(9) ,tester.MatchAndRemove(Token.TokenType.LPAREN).get() );
		Assert.assertEquals(lexed.get(10) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(11) ,tester.MatchAndRemove(Token.TokenType.COMMA).get() );
		Assert.assertEquals(lexed.get(12) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(13) ,tester.MatchAndRemove(Token.TokenType.COMMA).get() );
		Assert.assertEquals(lexed.get(14) ,tester.MatchAndRemove(Token.TokenType.STRINGLITERAL).get() );
		Assert.assertEquals(lexed.get(15) ,tester.MatchAndRemove(Token.TokenType.RPAREN).get() );
		Assert.assertEquals(lexed.get(16) ,tester.MatchAndRemove(Token.TokenType.RPAREN).get() );
		Assert.assertEquals(lexed.get(17) ,tester.MatchAndRemove(Token.TokenType.DOESNTEQUALS).get() );
		Assert.assertEquals(lexed.get(18) ,tester.MatchAndRemove(Token.TokenType.MINUS).get() );
		Assert.assertEquals(lexed.get(19) ,tester.MatchAndRemove(Token.TokenType.NUMBER).get() );
		Assert.assertEquals(lexed.get(20) ,tester.MatchAndRemove(Token.TokenType.RPAREN).get() );
		Assert.assertEquals(lexed.get(21) ,tester.MatchAndRemove(Token.TokenType.LBRACE).get() );
		Assert.assertEquals(lexed.get(22) ,tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );
		//if (c == "c")
		Assert.assertEquals(lexed.get(23) ,tester.MatchAndRemove(Token.TokenType.IF).get() );
		Assert.assertEquals(lexed.get(24) ,tester.MatchAndRemove(Token.TokenType.LPAREN).get() );
		Assert.assertEquals(lexed.get(25) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(26) ,tester.MatchAndRemove(Token.TokenType.EQUALSEQUALS).get() );
		Assert.assertEquals(lexed.get(27) ,tester.MatchAndRemove(Token.TokenType.STRINGLITERAL).get() );
		Assert.assertEquals(lexed.get(28) ,tester.MatchAndRemove(Token.TokenType.RPAREN).get() );
		Assert.assertEquals(lexed.get(29) ,tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );

		//count_only++
		Assert.assertEquals(lexed.get(30) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(31) ,tester.MatchAndRemove(Token.TokenType.PLUSPLUS).get() );
		Assert.assertEquals(lexed.get(32) ,tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );

		//else if (c == "s")
		Assert.assertEquals(lexed.get(33) ,tester.MatchAndRemove(Token.TokenType.ELSE).get() );
		Assert.assertEquals(lexed.get(34) ,tester.MatchAndRemove(Token.TokenType.IF).get() );
		Assert.assertEquals(lexed.get(35) ,tester.MatchAndRemove(Token.TokenType.LPAREN).get() );
		Assert.assertEquals(lexed.get(36) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(37) ,tester.MatchAndRemove(Token.TokenType.EQUALSEQUALS).get() );
		Assert.assertEquals(lexed.get(38) ,tester.MatchAndRemove(Token.TokenType.STRINGLITERAL).get() );
		Assert.assertEquals(lexed.get(39) ,tester.MatchAndRemove(Token.TokenType.RPAREN).get() );
		Assert.assertEquals(lexed.get(40) ,tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );
		//no_print++
		Assert.assertEquals(lexed.get(41) ,tester.MatchAndRemove(Token.TokenType.WORD).get() );
		Assert.assertEquals(lexed.get(42) ,tester.MatchAndRemove(Token.TokenType.PLUSPLUS).get() );
		Assert.assertEquals(lexed.get(43) ,tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );	
	}
	/*
	 * if while WORD WORD WORD WORD SHINE IN YOUR MIND 525600
	 */
	@Test
	public void Parser1Test2() throws IOException {
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Parser 1 Test 2.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		LinkedList<Token> lexedClone = new LinkedList<Token>();
		for(int i=0; i<lexed.size(); i++) {
			lexedClone.add(lexed.get(i));
		}
		TokenManager tester = new TokenManager(lexedClone);
		int num = 0;
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.IF).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WHILE).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.WORD).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.NUMBER).get() );
		num++;
		Assert.assertTrue(tester.MoreTokens());
		Assert.assertEquals(lexed.get(num), tester.Peek(0).get() );
		Assert.assertEquals(lexed.get(num), tester.MatchAndRemove(Token.TokenType.SEPARATOR).get() );
		num++;
		Assert.assertFalse(tester.MoreTokens());
		
	}
	/*
	@Test
	public void Parser1Test3() throws IOException {
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Parser 1 Test 3.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Assert.assertTrue(parser.AcceptSeparators());
		lexed.remove(0);
		Assert.assertTrue(parser.AcceptSeparators());
		lexed.remove(0);
		Assert.assertFalse(parser.AcceptSeparators());
	}
	*/
	/* Note: This worked with parser 1 methods, works as intended now but made the method fail.
	@Test
	public void Parser1Test4() throws IOException {
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Parser 1 Test 4.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		ProgramNode program = new ProgramNode();
		parser.ParseFunction(program);//
		Assert.assertEquals(program.toStringInternal2(),  "Name: foo\n"
				+ "Parameters: [param1, param2, param3]\n"
				+ "Statements: []\n\n\n");	
		
	}
	*/
	
	@Test
	public void Parser2Test1() throws IOException {
		String content  = "++a";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: PREINC\n");
		
	}
	
	@Test
	public void Parser2Test2() throws IOException {
		String content  = "++$b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: DOLLAR\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: DOLLAR\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: PREINC\n");
	}
	
	@Test
	public void Parser2Test3() throws IOException {
		String content  = "(++d)";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: d\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: d\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: PREINC\n");
		
	}
	
	@Test
	public void Parser2Test4() throws IOException {
		String content  = "-5";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 5\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: UNARYNEG");
		
	}
	
	@Test
	public void Parser2Test5() throws IOException {
		String content  = "`[abc]`";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Pattern Node: \n"
				+ "Pattern: [abc]");
		
	}
	
	@Test
	public void Parser2Test6() throws IOException {
		String content  = "e[++b]";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "VariableReferenceNode\n"
				+ "Variable Name: e\n"
				+ "Index: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: PREINC\n"
				+ "\n"
				+ "");
		
	}
	
	@Test
	public void Parser2Test7() throws IOException {
		String content  = "$7";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 7\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: DOLLAR");
		
	}
	
	@Test
	public void Parser3Test1() throws IOException {
		String content  = "hello - purple";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: hello\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: purple\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: SUBTRACT");
		
	}
	
	@Test
	public void Parser3Test2() throws IOException {
		String content  = "x++";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: x\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: x\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: POSTINC\n"
				+ "");
		
	}
	
	@Test
	public void Parser3Test3() throws IOException {
		String content  = "y--";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: y\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: y\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: POSTDEC\n"
				+ "");
		
	}
	
	@Test
	public void Parser3Test4() throws IOException {
		String content  = "2^3";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 2\n"
				+ "Right Node: Constant Value : 3\n"
				+ "Operation: EXPONENT");
		
	}
	
	@Test
	public void Parser3Test5() throws IOException {
		String content  = "2^3^4^5";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 2\n"
				+ "Right Node: OperationNode: \n"
				+ "Left Node: Constant Value : 3\n"
				+ "Right Node: OperationNode: \n"
				+ "Left Node: Constant Value : 4\n"
				+ "Right Node: Constant Value : 5\n"
				+ "Operation: EXPONENT\n"
				+ "Operation: EXPONENT\n"
				+ "Operation: EXPONENT");
		
	}
	
	@Test
	public void Parser3Test6() throws IOException {
		String content  = "10*20";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 10\n"
				+ "Right Node: Constant Value : 20\n"
				+ "Operation: MULTIPLY");
	}
	
	@Test
	public void Parser3Test7() throws IOException {
		String content  = "10/20";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 10\n"
				+ "Right Node: Constant Value : 20\n"
				+ "Operation: DIVIDE");
	}
	
	@Test
	public void Parser3Test8() throws IOException {
		String content  = "10%20";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 10\n"
				+ "Right Node: Constant Value : 20\n"
				+ "Operation: MODULO");
	}
	
	@Test
	public void Parser3Test9() throws IOException {
		String content  = "10*20/30%40";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: Constant Value : 10\n"
				+ "Right Node: Constant Value : 20\n"
				+ "Operation: MULTIPLY\n"
				+ "Right Node: Constant Value : 30\n"
				+ "Operation: DIVIDE\n"
				+ "Right Node: Constant Value : 40\n"
				+ "Operation: MODULO");
	}
	
	@Test
	public void Parser3Test10() throws IOException {
		String content  = "20+30";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 20\n"
				+ "Right Node: Constant Value : 30\n"
				+ "Operation: ADD");
	}
	
	@Test
	public void Parser3Test11() throws IOException {
		String content  = "20-30";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: Constant Value : 20\n"
				+ "Right Node: Constant Value : 30\n"
				+ "Operation: SUBTRACT");
	}
	
	@Test
	public void Parser3Test12() throws IOException {
		String content  = "1+2+3+4+5-6-7-8-9-10";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: Constant Value : 1\n"
				+ "Right Node: Constant Value : 2\n"
				+ "Operation: ADD\n"
				+ "Right Node: Constant Value : 3\n"
				+ "Operation: ADD\n"
				+ "Right Node: Constant Value : 4\n"
				+ "Operation: ADD\n"
				+ "Right Node: Constant Value : 5\n"
				+ "Operation: ADD\n"
				+ "Right Node: Constant Value : 6\n"
				+ "Operation: SUBTRACT\n"
				+ "Right Node: Constant Value : 7\n"
				+ "Operation: SUBTRACT\n"
				+ "Right Node: Constant Value : 8\n"
				+ "Operation: SUBTRACT\n"
				+ "Right Node: Constant Value : 9\n"
				+ "Operation: SUBTRACT\n"
				+ "Right Node: Constant Value : 10\n"
				+ "Operation: SUBTRACT");
	}
	
	@Test
	public void Parser3Test13() throws IOException {
		String content  = "string concattest";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: string\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: concattest\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: CONCATENATION");
	}
	
	@Test
	public void Parser3Test14() throws IOException {
		String content  = "string concattest tripletime";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: string\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: concattest\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: CONCATENATION\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: tripletime\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: CONCATENATION");
	}
	
	@Test
	public void Parser3Test15() throws IOException {
		String content  = "a==b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: EQ");
	}
	
	@Test
	public void Parser3Test16() throws IOException {
		String content  = "a<b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: LT");
	}
	
	@Test
	public void Parser3Test17() throws IOException {
		String content  = "a<=b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: LE");
	}
	
	@Test
	public void Parser3Test18() throws IOException {
		String content  = "a>b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: GT");
	}
	
	@Test
	public void Parser3Test19() throws IOException {
		String content  = "a>=b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: GE");
	}
	
	@Test
	public void Parser3Test20() throws IOException {
		String content  = "a~b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: MATCH");
	}
	
	@Test
	public void Parser3Test21() throws IOException {
		String content  = "a!~b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: NOTMATCH");
	}
	
	@Test
	public void Parser3Test22() throws IOException {
		String content  = "expr in array";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: expr\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: array\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: IN");
	}
	
	@Test
	public void Parser3Test23() throws IOException {
		String content  = "literallydoesntmatterwhatthisis in anythinganothervariablereference";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: literallydoesntmatterwhatthisis\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: anythinganothervariablereference\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: IN");
	}
	
	@Test
	public void Parser3Test24() throws IOException {
		String content  = "a && b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: AND");
	}
	
	@Test
	public void Parser3Test25() throws IOException {
		String content  = "a && b && c";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: AND\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: c\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: AND");
	}
	
	@Test
	public void Parser3Test26() throws IOException {
		String content  = "a || b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: OR");
	}
	
	@Test
	public void Parser3Test27() throws IOException {
		String content  = "a || b || c";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "OperationNode: \n"
				+ "Left Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: OR\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: c\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: OR");
	}
	
	@Test
	public void Parser3Test28() throws IOException {
		String content  = "a>b ? a++ : a--";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "TernaryNode: \n"
				+ "Expression: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: GT\n"
				+ "TrueCase: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: POSTINC\n"
				+ "\n"
				+ "FalseCase: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: POSTDEC\n"
				+ "\n");
	}
	
	@Test
	public void Parser3Test29() throws IOException {
		String content  = "a = b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: EQ\n");
	}
	
	@Test
	public void Parser3Test30() throws IOException {
		String content  = "a ^= b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: EXPONENT\n"
				+ "");
	}
	
	@Test
	public void Parser3Test31() throws IOException {
		String content  = "a %= b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: MODULO\n"
				+ "");
	}
	
	@Test
	public void Parser3Test32() throws IOException {
		String content  = "a *= b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: MULTIPLY\n"
				+ "");
	}
	
	@Test
	public void Parser3Test33() throws IOException {
		String content  = "a /= b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: DIVIDE\n"
				+ "");
	}
	
	@Test
	public void Parser3Test34() throws IOException {
		String content  = "a += b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: ADD\n"
				+ "");
	}
	
	@Test
	public void Parser3Test35() throws IOException {
		String content  = "a -= b";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Operation: SUBTRACT\n"
				+ "");
	}
	
	@Test
	public void Parser3Test36() throws IOException {
		String content  = "a ^= b %= c ^= d /= e += f -= g = ";
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		Optional<Node> result = parser.ParseOperation();
		String toStringTransfer = result.get().toString();
		Assert.assertEquals(toStringTransfer, "Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: a\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: b\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: c\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: c\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: d\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: d\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: e\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: e\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: f\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: f\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: g\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: g\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: EQ\n"
				+ "\n"
				+ "Operation: SUBTRACT\n"
				+ "\n"
				+ "Operation: ADD\n"
				+ "\n"
				+ "Operation: DIVIDE\n"
				+ "\n"
				+ "Operation: EXPONENT\n"
				+ "\n"
				+ "Operation: MODULO\n"
				+ "\n"
				+ "Operation: EXPONENT\n"
				+ "");
	}
	
	@Test
	public void Parser4Test1() throws IOException {
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Parser 4 Test 1.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> lexed = lexer.Lex();
		Parser parser = new Parser(lexed);
		BlockNode contents = parser.ParseBlock();
		Assert.assertEquals(contents.toString(), "BlockNode: \n"
				+ "Condition:No Node Present\n"
				+ "Statements: Statement 1: ForEachNode: \n"
				+ "Conditions:\n"
				+ " ConditionLeft: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: i\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: i\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Constant Value : 1\n"
				+ "Operation: EQ\n"
				+ "\n"
				+ "ConditionMiddle: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: i\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: Constant Value : 25\n"
				+ "Operation: LE\n"
				+ "ConditionRight: Assignment Node: \n"
				+ "Target Node: VariableReferenceNode\n"
				+ "Variable Name: i\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Expression Node: OperationNode: \n"
				+ "Left Node: VariableReferenceNode\n"
				+ "Variable Name: i\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Right Node: No Node Present\n"
				+ "Operation: POSTINC\n"
				+ "\n"
				+ "Statements: BlockNode: \n"
				+ "Condition:No Node Present\n"
				+ "Statements: Statement 2: FunctionCallNode: \n"
				+ "Name: VariableReferenceNode\n"
				+ "Variable Name: printfmod\n"
				+ "Index: No Index Present\n"
				+ "\n"
				+ "Parameters: [Constant Value : %d = %sn, VariableReferenceNode\n"
				+ "Variable Name: i\n"
				+ "Index: No Index Present\n"
				+ ", VariableReferenceNode\n"
				+ "Variable Name: letter\n"
				+ "Index: No Index Present\n"
				+ "]");
	}
	
	
}
