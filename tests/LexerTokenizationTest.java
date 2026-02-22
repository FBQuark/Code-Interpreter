import java.util.LinkedList;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

@Ignore("Scaffold test file for future expansion")
public class LexerTokenizationTest {

    @Test
    public void lexesKeywordsWordsAndSeparators() {
        String source = "BEGIN alpha while beta\nEND";
        Lexer lexer = new Lexer(source);

        LinkedList<Token> tokens = lexer.Lex();

        Assert.assertNotNull(tokens);
        Assert.assertTrue(tokens.size() >= 6);
        Assert.assertEquals(Token.TokenType.BEGIN, tokens.get(0).GetType());
        Assert.assertEquals(Token.TokenType.WORD, tokens.get(1).GetType());
        Assert.assertEquals(Token.TokenType.WHILE, tokens.get(2).GetType());
    }

    @Test
    public void lexesIntegerAndDecimalNumbers() {
        String source = "42 3.14";
        Lexer lexer = new Lexer(source);

        LinkedList<Token> tokens = lexer.Lex();

        Assert.assertNotNull(tokens);
        Assert.assertTrue(tokens.toString().contains("NUMBER(42)"));
        Assert.assertTrue(tokens.toString().contains("NUMBER(3.14)"));
    }
}
