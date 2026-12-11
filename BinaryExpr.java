import java.util.Set;

public class BinaryExpr extends Expr {
   private final Expr left;
   private final String operator;
   private final Expr right;

   public BinaryExpr( Expr left, String operator, Expr right ) {
      this.left = left;
      this.operator = operator;
      this.right = right;
   }

   @Override
   public String show( ) {
      if ( right instanceof BinaryExpr ) {
         return left.show( ) + " " + operator + " ( " + right.show( ) + " )";
      }
      return left.show( ) + " " + operator + " " + right.show( );
   }

   @Override
   public String tree( int depth ) {
      return indent( depth ) + "binary " + operator + "\n"
           + left.tree( depth + 1 )
           + right.tree( depth + 1 );
   }

   @Override
   public void collectVars( Set<String> out ) {
      left.collectVars( out );
      right.collectVars( out );
   }
}
