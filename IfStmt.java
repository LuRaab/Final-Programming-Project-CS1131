import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


public class IfStmt extends Stmt { 
	
	private Expr condition;
	private List<Stmt> body;

	// constructor
	public IfStmt( Expr condition, List<Stmt> body ) { 
		this.condition = condition;
		this.body = body;
		
	}

	/** The statement as Tiny text on one line, without its body: "while r > 0". */
	@Override
   	public String show( ){
		return "if " + condition.show( ) + " then";
	}

   	/** The subtree as indented text, one node per line, two spaces per level. */
	@Override
   	public String tree( int depth ){
		String result = indent( depth ) + "If\n";
		result += condition.tree( depth + 1 );

		for( Stmt stmt : body ) {
			result += stmt.tree( depth + 1 );
		}

		return result;
	}

   
   	/** The variable this statement defines, or null if it defines none. */
	@Override
   	public String def( ){
		return null;
	}
	
	@Override
	public String prettyPrint( int depth ) {
		String result = indent( depth ) + show( ) + "\n";

		for( Stmt stmt : body ) { 
			result += stmt.prettyPrint( depth + 1 );
		}

		result += indent( depth ) + "end\n";

		return result;
	}

	
}
