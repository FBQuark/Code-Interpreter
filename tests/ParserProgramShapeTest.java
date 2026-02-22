import java.util.LinkedList;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

@Ignore("Scaffold test file for future expansion")
public class ParserProgramShapeTest {

    @Test
    public void parsesBeginAndEndBlocksIntoProgramNode() {
        String source = "BEGIN { print x } END { print y }";
        Lexer lexer = new Lexer(source);
        LinkedList<Token> tokens = lexer.Lex();
        Parser parser = new Parser(tokens);

        ProgramNode program = parser.Parse();

        Assert.assertNotNull(program);
        Assert.assertEquals(1, program.getBeginBN().size());
        Assert.assertEquals(1, program.getEndBN().size());
    }

    @Test
    public void parsesFunctionDefinitionIntoFunctionList() {
        String source = "function add(a,b){ return a+b }";
        Lexer lexer = new Lexer(source);
        LinkedList<Token> tokens = lexer.Lex();
        Parser parser = new Parser(tokens);

        ProgramNode program = parser.Parse();

        Assert.assertNotNull(program);
        Assert.assertTrue(program.getFunctionNodeNum() >= 1);
        Assert.assertEquals("add", program.getFunctionNode(0).getFunctionName());
    }
}
