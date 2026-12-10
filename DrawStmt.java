//Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * DrawStmt: one of the seven drawing commands that are a command word and
 * a list of arguments: size, fill, stroke, line, circle, rectangle, and
 * polygon. One class serves all seven, because they differ only in the
 * word and in how many arguments they take. The parser checks the number
 * of arguments, so this class only holds them.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class DrawStmt extends Stmt {
   private final String word;            // the command word: "circle"
   private final List<Expr> arguments;   // the arguments, in order

   public DrawStmt( String word, List<Expr> arguments ) {
      this.word = word;
      this.arguments = arguments;
   }

   public String getWord( ) {
      return word;
   }

   public List<Expr> getArguments( ) {
      return arguments;
   }

   /**
    * The command as Tiny text: the word, then every argument. The tree
    * holds no parentheses, so an argument that is an operator node gets
    * them back: "rectangle x ( 190 - x ) 10 x".
    */
   @Override
   public String show( ) {
      StringBuilder out = new StringBuilder( word );
      for ( Expr argument : arguments ) {
         out.append( " " ).append( showArgument( argument ) );
      }
      return out.toString( );
   }

   /** The word on its own line, then each argument's subtree, one level deeper. */
   @Override
   public String tree( int depth ) {
      StringBuilder out = new StringBuilder( indent( depth ) + word + "\n" );
      for ( Expr argument : arguments ) {
         out.append( argument.tree( depth + 1 ) );
      }
      return out.toString( );
   }

   /** A drawing command defines no variable. */
   @Override
   public String def( ) {
      return null;
   }

   /** Every variable in the arguments, in order of appearance. */
   @Override
   public Set<String> use( ) {
      Set<String> variables = new LinkedHashSet<>( );
      for ( Expr argument : arguments ) {
         argument.collectVars( variables );
      }
      return variables;
   }

   /**
    * One argument as Tiny text. An argument must be a single operand, so
    * an operator node is wrapped in parentheses. TextStmt uses this too.
    */
   static String showArgument( Expr argument ) {
      if ( argument instanceof BinaryExpr ) {
         return "( " + argument.show( ) + " )";
      }
      return argument.show( );
   }
}
