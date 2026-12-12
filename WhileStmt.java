import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


public class WhileStmt extends Stmt { 
	
	private Expr condition;
	private List<Stmt> body;

	// constructor
	public WhileStmt( Expr condition, List<Stmt> body ) { 
		this.condition = condition;
		this.body = body;
		
	}
	@Override
	public Set<String>use(){
		Set<String> variables = new LinkedHashSet<>();
		condition.collectVars(variables);
		return variables;
	}


	@Override
   	public String show( ){
		return "while " + condition.show( );
	}

   
	@Override
   	public String tree( int depth ){
		String result = indent( depth ) + "while\n";
		result += condition.tree( depth + 1 ) + "  do\n";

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
		String result = indent( depth ) + "while " + condition.show( ) + " do\n";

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
		int i = 0;
		while(condition.value(machine) != 0){
			System.out.println("Loop: "+i++);
			System.out.println(condition.value(machine));
			for(Stmt s : body){
				s.run(machine);
			}
		}	
	}

}
