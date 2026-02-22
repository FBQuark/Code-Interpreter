import java.util.LinkedList;
import java.util.Optional;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

@Ignore("Scaffold test file for future expansion")
public class ParserExpressionSmokeTest {

    @Test
    public void parsesPreIncrementAsAssignmentNode() {
        String source = "++counter";
        Lexer lexer = new Lexer(source);
        LinkedList<Token> tokens = lexer.Lex();
        Parser parser = new Parser(tokens);

        Optional<Node> parsed = parser.ParseOperation();

        Assert.assertTrue(parsed.isPresent());
        Assert.assertTrue(parsed.get() instanceof AssignmentNode);
    }

    @Test
    public void parsesSimpleBinaryExpression() {
        String source = "5+7";
        Lexer lexer = new Lexer(source);
        LinkedList<Token> tokens = lexer.Lex();
        Parser parser = new Parser(tokens);

        Optional<Node> parsed = parser.ParseOperation();

        Assert.assertTrue(parsed.isPresent());
        Assert.assertNotNull(parsed.get().toString());
    }
}
