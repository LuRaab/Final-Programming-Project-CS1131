import java.util.Set;
import java.util.LinkedHashSet;

public class WriteStmt extends Stmt {
   private Expr expression;

   public WriteStmt( Expr expression ) {
      this.expression = expression;
   }

   public Expr getExpression( ) {
      return expression;
   }

   @Override
   public String def( ) {
      return null;
   }

   @Override
   public Set<String> use( ) {
      Set<String> variables = new LinkedHashSet<>( );
      expression.collectVars( variables );
      return variables;
   }

   @Override
   public String show( ) {
      return "write " + expression.show( );
   }

   @Override
   public String tree( int depth ) {
      return indent( depth ) + "write\n" + expression.tree( depth + 1 );
   }
}
