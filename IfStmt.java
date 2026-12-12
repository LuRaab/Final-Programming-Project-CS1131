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
		return "if " + condition.show( );
	}

   	/** The subtree as indented text, one node per line, two spaces per level. */
	@Override
   	public String tree( int depth ){
		String result = indent( depth ) + "if\n";
		result += condition.tree( depth + 1 ) + "    then\n";

		for( Stmt stmt : body ) {
			result += stmt.tree( depth + 1 );
		}

		return result;
	}
	@Override
	public Set<String> use(){
	Set<String> variables = new LinkedHashSet<>();
	condition.collectVars( variables );
	return variables;
}

   
   	/** The variable this statement defines, or null if it defines none. */
	@Override
   	public String def( ){
		return null;
	}
	
	@Override
	public String prettyPrint( int depth ) {
		String result = indent( depth ) + "if " + condition.show( ) + " then\n";

		for( Stmt stmt : body ) { 
			result += stmt.prettyPrint( depth + 1 );
		}

		result += indent( depth ) + "end\n";

		return result;
	}
	
	@Override
	public void number(List<Stmt> order, Stmt enclosing) {
    		super.number(order, enclosing);

    		for (Stmt stmt : body) {
        		stmt.number(order, this);
    		}
	}
	
	@Override
	public void run(Machine machine){
	if(condition.value(machine) != 0){
	  for (Stmt s : body){
	    s.run(machine);
	  }
	}



	
	}
	
}
