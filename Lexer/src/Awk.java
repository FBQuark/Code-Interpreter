import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;

public class Awk {
	
	public static void main(String[] args) throws IOException {
		
		Path myPath = Paths.get("C:\\Users\\domin\\Documents\\Fall 2023\\notepad test.txt");
		String content  = new String(Files.readAllBytes(myPath));
		
		Lexer lexer = new Lexer(content);
		
		LinkedList<Token> tokens = lexer.Lex();
		
		System.out.println(tokens.toString());
	}
}
