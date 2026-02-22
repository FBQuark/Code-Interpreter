import java.util.LinkedList;
import java.util.Optional;

public class TokenManager {
	private LinkedList<Token> tokens;
	
	
	TokenManager(LinkedList<Token> tokens) {
		this.tokens = new LinkedList<Token>();
		this.tokens = tokens;
		
	}
	
	Optional<Token> Peek(int j) {
		if(j < tokens.size() ) {
			return Optional.of(tokens.get(j));
		}
		
		return Optional.empty();
	}
	
	boolean MoreTokens() {
		if(tokens.isEmpty()) {
			return false;
		}
		return true;
	}
	
	Optional<Token> MatchAndRemove(Token.TokenType t) {
		Token currToken = tokens.get(0);
		if(t == currToken.GetType()) {
			tokens.remove(0);
			return Optional.of(currToken);
		}
			
		return Optional.empty();		
	}
}
