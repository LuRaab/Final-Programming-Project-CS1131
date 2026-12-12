//Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * TextStmt: the text command. It holds its two arguments, x and y, and
 * its words as one string, joined by single spaces. The words are words
 * to be written, not variables, so they are never uses.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class TextStmt extends Stmt {
   private final Expr x;
   private final Expr y;
   private final String words;     // "n rings"

   public TextStmt( Expr x, Expr y, String words ) {
      this.x = x;
      this.y = y;
      this.words = words;
   }

   public Expr getX( ) {
      return x;
   }

   public Expr getY( ) {
      return y;
   }

   public String getWords( ) {
      return words;
   }

   /** The command as Tiny text: "text 120 290 n rings". */
   @Override
   public String show( ) {
      return "text " + DrawStmt.showArgument( x ) + " " + DrawStmt.showArgument( y ) + " " + words;
   }

   /** The words in double quotes on the text line, then the two arguments, one level deeper. */
   @Override
   public String tree( int depth ) {
      return indent( depth ) + "text \"" + words + "\"\n"
           + x.tree( depth + 1 )
           + y.tree( depth + 1 );
   }

   /** A text defines no variable. */
   @Override
   public String def( ) {
      return null;
   }

   /** The variables in the two arguments. The words are not variables. */
   @Override
   public Set<String> use( ) {
      Set<String> variables = new LinkedHashSet<>( );
      x.collectVars( variables );
      y.collectVars( variables );
      return variables;
   }

   /**
    * Finds the values of x and y, builds the Midterm Text shape with the
    * machine's two colors, and lets it write its words on the bitmap.
    */
   @Override
   public void run( Machine machine ) {
      int xValue = x.value( machine );
      int yValue = y.value( machine );
      Shape shape = new Text( xValue, yValue, words,
                              DrawStmt.rgba( machine.getFill( ) ), DrawStmt.rgba( machine.getStroke( ) ) );
      shape.draw( machine.bitmap( ).gc( ) );
   }
}
