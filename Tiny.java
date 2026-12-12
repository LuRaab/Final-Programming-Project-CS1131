import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

/**
 * Tiny: the driver of the Final Project, as far as Lab 13 takes it.
 * java Tiny --expr "2 + ( 3 * 4 )" parses one expression and prints its
 * tree. --ast and --pretty are Milestone 1. --defuse and --run are
 * Milestone 2: the definitions/uses table, and running the program.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Tiny {
   public static void main( String[] args ) throws IOException {
      if ( args.length == 2 && args[ 0 ].equals( "--expr" ) ) {
         try {
            Expr tree = Parser.parseExpression( args[ 1 ] );
            if ( tree == null ) {
               System.out.println( "no tree yet: operand( ) returned null" );
            } else {
               System.out.print( tree.tree( 0 ) );
            }
         } catch ( SyntaxError e ) {
            System.out.println( e.getMessage( ) );
         }
      } else if ( args.length == 2 && args[ 0 ].equals( "--ast" ) ) {
         try {
            System.out.print( Parser.parse( Files.readString( Path.of( args[ 1 ] ) ) ).tree( ) );
         } catch ( SyntaxError e ) {
            System.out.println( e.getMessage( ) );
         }
      } else if ( args.length == 2 && args[ 0 ].equals( "--pretty" ) ) {
         try {
            System.out.print( Parser.parse( Files.readString( Path.of( args[ 1 ] ) ) ).prettyPrint( ) );
         } catch ( SyntaxError e ) {
            System.out.println( e.getMessage( ) );
         }
      } else if ( args.length == 2 && args[ 0 ].equals( "--defuse" ) ) {
         try {
            System.out.print( defUseTable( Parser.parse( Files.readString( Path.of( args[ 1 ] ) ) ).statements( ) ) );
         } catch ( SyntaxError e ) {
            System.out.println( e.getMessage( ) );
         }
      } else if ( ( args.length == 2 || args.length == 3 ) && args[ 0 ].equals( "--run" ) ) {
         run( args[ 1 ], args.length == 3 ? args[ 2 ] : null );
      } else {
         System.out.println( "usage: java Tiny --expr \"2 + ( 3 * 4 )\"" );
         System.out.println( "       java Tiny --ast file.tiny" );
         System.out.println( "       java Tiny --pretty file.tiny" );
         System.out.println( "       java Tiny --defuse file.tiny" );
         System.out.println( "       java Tiny --run file.tiny [picture.png]" );
      }
   }

   /**
    * Milestone 2, --run: runs the program in a file, with the keyboard as
    * its input. Prints what the program wrote. If the program opened a
    * canvas, saves the picture as a PNG when a file name was given (picture
    * is null when it was not) and shows it in a window titled Tiny. After a
    * RunError, prints what was written before the error, then the message.
    */
   private static void run( String file, String picture ) throws IOException {
      Bitmap bitmap = new Bitmap( );
      Machine machine = new Machine( new Scanner( System.in ), bitmap );
      try {
         Program program = Parser.parse( Files.readString( Path.of( file ) ) );
         program.run( machine );
         System.out.print( machine.output( ) );
         if ( bitmap.isOpen( ) ) {
            if ( picture != null ) {
               bitmap.save( picture );
            }
            bitmap.show( "Tiny" );      // the program ends when the window is closed
         }
      } catch ( SyntaxError e ) {
         System.out.println( e.getMessage( ) );
      } catch ( RunError e ) {
         System.out.print( machine.output( ) );
         System.out.println( e.getMessage( ) );
         Bitmap.close( );               // no window was shown, so end JavaFX ourselves
      }
   }

   /** Milestone 2 of the project. It is here so that DefUseTest compiles. */
   public static String defUseTable( List<Stmt> statements ) {
	  String table = String.format( "%-4s%-26s%-8s%s\n", "#", "statement", "def", "use" );
	 for ( Stmt statement : statements ) {
	 String def = statement.def( ) == null ? "-" : statement.def( );
	 String use = statement.use( ).isEmpty( ) ? "-" : String.join( ", ", statement.use( ) );
	 table += String.format( "%-4d%-26s%-8s%s\n", statement.getNumber( ), statement.show( ), def, use );
	 }
	 return table;
   }
}
