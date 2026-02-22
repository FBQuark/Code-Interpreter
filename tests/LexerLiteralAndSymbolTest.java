import java.util.LinkedList;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

@Ignore("Scaffold test file for future expansion")
public class LexerLiteralAndSymbolTest {

    @Test
    public void lexesStringLiteralAndPatternLiteral() {
        String source = "\"hello world\" `[a-z]+`";
        Lexer lexer = new Lexer(source);

        LinkedList<Token> tokens = lexer.Lex();

        Assert.assertNotNull(tokens);
        Assert.assertTrue(tokens.toString().contains("STRINGLITERAL(hello world)"));
        Assert.assertTrue(tokens.toString().contains("PATTERN([a-z]+)"));
    }

    @Test
    public void lexesDualAndSingleCharacterSymbols() {
        String source = "a>=b && c!=d";
        Lexer lexer = new Lexer(source);

        LinkedList<Token> tokens = lexer.Lex();

        Assert.assertNotNull(tokens);
        Assert.assertTrue(tokens.toString().contains("GREATERTHANEQUALS"));
        Assert.assertTrue(tokens.toString().contains("ANDAND"));
        Assert.assertTrue(tokens.toString().contains("DOESNTEQUALS"));
    }
}
