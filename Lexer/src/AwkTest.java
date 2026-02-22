import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import org.junit.Assert;
import org.junit.Test;


public class AwkTest {
	
	@Test
	public void WordTest1() {
	String input = "Purple Pineapple";
	Lexer lexer = new Lexer(input);
	
	LinkedList<Token> finishedlist = lexer.Lex();
	
	Assert.assertEquals(3, finishedlist.size());
	
	Assert.assertEquals("[WORD(Purple), WORD(Pineapple), SEPARATOR]", finishedlist.toString());
	
	}
	
	@Test
	public void NumTest1() {
	String input = "69000  3.14159";
	Lexer lexer = new Lexer(input);
	LinkedList<Token> finishedlist = lexer.Lex();
	
	Assert.assertEquals(3,  finishedlist.size());
	
	Assert.assertEquals("[NUMBER(69000), NUMBER(3.14159), SEPARATOR]", finishedlist.toString());
	
	}
	
	@Test
	public void Lex1Test3() {
		String input = "John Doe Does a Backlip 54.6 Times 345 ";
		Lexer lexer = new Lexer(input);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(9,  finishedlist.size());
		
		Assert.assertEquals("[WORD(John), WORD(Doe), WORD(Does), WORD(a), WORD(Backlip), NUMBER(54.6), WORD(Times), NUMBER(345), SEPARATOR]", finishedlist.toString());
		
	}
	
	@Test
	public void Lexer2Test1() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 Test 1.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(2, finishedlist.size());
		
		Assert.assertEquals("[STRINGLITERAL(Te$t!ng), SEPARATOR]", finishedlist.toString());
	}
	
	
	@Test
	public void Lexer2Test2() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 Test 2.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals("[STRINGLITERAL(She said, \"hello there\", and then she left.), WORD(endWord), SEPARATOR]", finishedlist.toString());
	}
	
	
	
	@Test
	public void Lexer2Test3() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 Test 3.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(5, finishedlist.size());
		
		Assert.assertEquals("[PATTERN(This is a Pattern), SEPARATOR, SEPARATOR, WORD(something), SEPARATOR]", finishedlist.toString());
	}
	
	@Test
	public void Lexer2Test4() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 Test 4.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(5, finishedlist.size());
		
		Assert.assertEquals("[APPEND, WORD(double), WORD(symbol), WORD(test), SEPARATOR]", finishedlist.toString());
	}
	
	@Test
	public void Lexer2Test5() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 Test 5.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(6, finishedlist.size());
		
		Assert.assertEquals("[WORD(Test), SEPARATOR, SEPARATOR, WORD(new), WORD(line), SEPARATOR]", finishedlist.toString());
	}
	
	@Test
	public void Lexer2HASHULTIMATE() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 HASHULTIMATE.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(62, finishedlist.size());
		
		Assert.assertEquals("[WHILE, IF, DO, FOR, BREAK, CONTINUE, RETURN, BEGIN, END, PRINT, PRINTF, SEPARATOR,"
				+ " NEXT, IN, DELETE, GETLINE, EXIT, NEXTFILE, FUNCTION, SEPARATOR,"
				+ " SEPARATOR, GREATERTHANEQUALS, PLUSPLUS, MINUSMINUS, LESSTHANEQUALS, EQUALSEQUALS, DOESNTEQUALS, EXPONENTEQUALS, "
				+ "MODULOEQUALS, TIMESEQUALS, DIVIDEEQUALS, PLUSEQUALS, MINUSEQUALS, DOESNTMATCH, ANDAND, APPEND, OROR, SEPARATOR, "
				+ "LBRACE, RBRACE, LBRACKET, RBRACKET, LPAREN, RPAREN, DOLLARSIGN, MATCH, EQUALS, LESSTHAN, "
				+ "GREATERTHAN, EXCLAMATION, PLUS, EXPONENT, MINUS, QUESTIONMARK, COLON, TIMES, SLASH, MODULO, SINGLEOR, COMMA, SEPARATOR,"
				+ " SEPARATOR]", finishedlist.toString());
	}
	
	@Test
	public void Lexer2Test7() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 Test 7.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals(10, finishedlist.size());
		
		Assert.assertEquals("[WORD(These), WORD(are), WORD(some), WORD(words), SEPARATOR, SEPARATOR, SEPARATOR, WORD(chwekfjefuvkj3u53439_48fhud), SEPARATOR, SEPARATOR]", finishedlist.toString());
	}
	
	
	@Test
	public void Lexer2AWKGAUNTLET1() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Lexer 2 AWKGAUNTLET1.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		/*This is the code getting inserted into the Gauntlet
 * # alarm.awk --- set an alarm
#
# Requires getlocaltime() library function
# usage: alarm time [ "message" [ count [ delay ] ] ]

BEGIN {
    # Initial argument sanity checking
    usage1 = "usage: alarm time ['message' [count [delay]]]"
    usage2 = sprintf("\t(%s) time ::= hh:mm", ARGV[1])

    if (ARGC < 2) {
        print usage1 > "/dev/stderr"
        print usage2 > "/dev/stderr"
        exit 1
    }
    switch (ARGC) {
    case 5:
        delay = ARGV[4] + 0
        # fall through
    case 4:
        count = ARGV[3] + 0
        # fall through
    case 3:
        message = ARGV[2]
        break
    default:
        if (ARGV[1] !~ /[[:digit:]]?[[:digit:]]:[[:digit:]]{2}/) {
            print usage1 > "/dev/stderr"
            print usage2 > "/dev/stderr"
            exit 1
        }
        break
    }

    # set defaults for once we reach the desired time
    if (delay == 0)
        delay = 180    # 3 minutes
    if (count == 0)
        count = 5
    if (message == "")
        message = sprintf("\aIt is now %s!\a", ARGV[1])
    else if (index(message, "\a") == 0)
        message = "\a" message "\a"
		 */
		Assert.assertEquals("[SEPARATOR, SEPARATOR, SEPARATOR, SEPARATOR, SEPARATOR, SEPARATOR, SEPARATOR,"
				+ " SEPARATOR, SEPARATOR, BEGIN, LBRACE, SEPARATOR, SEPARATOR, SEPARATOR, WORD(usage1), "
				+ "EQUALS, STRINGLITERAL(usage: alarm time ['message' [count [delay]]]), SEPARATOR, WORD(usage2),"
				+ " EQUALS, WORD(sprintf), LPAREN, STRINGLITERAL(t(%s) time ::= hh:mm), COMMA, WORD(ARGV),"
				+ " LBRACKET, NUMBER(1), RBRACKET, RPAREN, SEPARATOR, SEPARATOR, IF, LPAREN,"
				+ " WORD(ARGC), LESSTHAN, NUMBER(2), RPAREN, LBRACE, SEPARATOR, PRINT, WORD(usage1), GREATERTHAN,"
				+ " STRINGLITERAL(/dev/stderr), SEPARATOR, PRINT, WORD(usage2), GREATERTHAN, STRINGLITERAL(/dev/stderr), SEPARATOR,"
				+ " EXIT, NUMBER(1), SEPARATOR, RBRACE, SEPARATOR, WORD(switch), LPAREN, WORD(ARGC), RPAREN,"
				+ " LBRACE, SEPARATOR, WORD(case), NUMBER(5), COLON, SEPARATOR, WORD(delay), EQUALS, WORD(ARGV), LBRACKET,"
				+ " NUMBER(4), RBRACKET, PLUS, NUMBER(0), SEPARATOR, SEPARATOR, SEPARATOR, WORD(case), NUMBER(4), COLON, "
				+ "SEPARATOR, WORD(count), EQUALS, WORD(ARGV), LBRACKET, NUMBER(3), RBRACKET, PLUS, NUMBER(0), SEPARATOR,"
				+ " SEPARATOR, SEPARATOR, WORD(case), NUMBER(3), COLON, SEPARATOR, WORD(message), EQUALS, WORD(ARGV), LBRACKET,"
				+ " NUMBER(2), RBRACKET, SEPARATOR, BREAK, SEPARATOR, WORD(default), COLON, SEPARATOR, IF, LPAREN,"
				+ " WORD(ARGV), LBRACKET, NUMBER(1), RBRACKET, DOESNTMATCH, SLASH, LBRACKET, LBRACKET, COLON, "
				+ "WORD(digit), COLON, RBRACKET, RBRACKET, QUESTIONMARK, LBRACKET, LBRACKET, COLON, WORD(digit), "
				+ "COLON, RBRACKET, RBRACKET, COLON, LBRACKET, LBRACKET, COLON, WORD(digit), COLON, RBRACKET,"
				+ " RBRACKET, LBRACE, NUMBER(2), RBRACE, SLASH, RPAREN, LBRACE, SEPARATOR, PRINT, "
				+ "WORD(usage1), GREATERTHAN, STRINGLITERAL(/dev/stderr), SEPARATOR, PRINT, WORD(usage2), GREATERTHAN,"
				+ " STRINGLITERAL(/dev/stderr), SEPARATOR, EXIT, NUMBER(1), SEPARATOR, RBRACE, SEPARATOR, BREAK, "
				+ "SEPARATOR, RBRACE, SEPARATOR, SEPARATOR, SEPARATOR, SEPARATOR, IF, LPAREN, WORD(delay), "
				+ "EQUALSEQUALS, NUMBER(0), RPAREN, SEPARATOR, WORD(delay), EQUALS, NUMBER(180), SEPARATOR, "
				+ "SEPARATOR, IF, LPAREN, WORD(count), EQUALSEQUALS, NUMBER(0), RPAREN, SEPARATOR, "
				+ "WORD(count), EQUALS, NUMBER(5), SEPARATOR, IF, LPAREN, WORD(message), EQUALSEQUALS, STRINGLITERAL,"
				+ " RPAREN, SEPARATOR, WORD(message), EQUALS, WORD(sprintf), LPAREN, STRINGLITERAL(aIt is now %s!a),"
				+ " COMMA, WORD(ARGV), LBRACKET, NUMBER(1), RBRACKET, RPAREN, SEPARATOR, WORD(else),"
				+ " IF, LPAREN, WORD(index), LPAREN, WORD(message), COMMA, STRINGLITERAL(a), RPAREN,"
				+ " EQUALSEQUALS, NUMBER(0), RPAREN, SEPARATOR, WORD(message), EQUALS, STRINGLITERAL(a), WORD(message),"
				+ " STRINGLITERAL(a), SEPARATOR]", finishedlist.toString());
		
	}
	
	
	public void Lexer2AWKGAUNTLET2() throws IOException{
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\Code from AWK.txt");
		String content  = new String(Files.readAllBytes(myPath));
		Lexer lexer = new Lexer(content);
		LinkedList<Token> finishedlist = lexer.Lex();
		
		Assert.assertEquals("", finishedlist.toString());
	}
} 
