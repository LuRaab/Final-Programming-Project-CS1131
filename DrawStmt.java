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

   /**
    * Carries the command out. The value of every argument is found first,
    * from left to right. size opens the canvas, and fill and stroke set
    * the machine's colors. A shape command builds the Midterm shape from
    * the values and the machine's two colors, and the shape draws itself
    * on the GraphicsContext of the machine's bitmap.
    */
   @Override
   public void run( Machine machine ) {
      int[] v = new int[ arguments.size( ) ];
      for ( int i = 0; i < v.length; i++ ) {
         v[ i ] = arguments.get( i ).value( machine );
      }
      switch ( word ) {
         case "size":
            machine.bitmap( ).open( v[ 0 ], v[ 1 ] );
            return;
         case "fill":
            machine.setFill( v[ 0 ], v[ 1 ], v[ 2 ], v[ 3 ] );
            return;
         case "stroke":
            machine.setStroke( v[ 0 ], v[ 1 ], v[ 2 ], v[ 3 ] );
            return;
         default:
            break;
      }
      Rgba fill = rgba( machine.getFill( ) );
      Rgba stroke = rgba( machine.getStroke( ) );
      Shape shape;
      switch ( word ) {
         case "line":
            shape = new Line( v[ 0 ], v[ 1 ], v[ 2 ], v[ 3 ], fill, stroke );
            break;
         case "circle":
            shape = new Circle( v[ 0 ], v[ 1 ], v[ 2 ], fill, stroke );
            break;
         case "rectangle":
            shape = new Rect( v[ 0 ], v[ 1 ], v[ 2 ], v[ 3 ], fill, stroke );
            break;
         case "polygon":
            double[] xs = new double[ v.length / 2 ];
            double[] ys = new double[ v.length / 2 ];
            for ( int i = 0; i < xs.length; i++ ) {
               xs[ i ] = v[ 2 * i ];
               ys[ i ] = v[ 2 * i + 1 ];
            }
            shape = new Polygon( xs, ys, fill, stroke );
            break;
         default:
            throw new RunError( word + " is not a drawing command" );
      }
      shape.draw( machine.bitmap( ).gc( ) );
   }

   /**
    * One of the machine's colors (red, green, blue, opacity 0 to 100) as
    * a Midterm Rgba, whose opacity is 0.0 to 1.0. TextStmt uses this too.
    */
   static Rgba rgba( int[] color ) {
      return new Rgba( color[ 0 ], color[ 1 ], color[ 2 ], color[ 3 ] / 100.0 );
   }
}
