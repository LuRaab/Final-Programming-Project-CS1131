import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Tiny: the driver of the Final Project, as far as Lab 13 takes it.
 * java Tiny --expr "2 + ( 3 * 4 )" parses one expression and prints its
 * tree. The other options are Milestone 1 and Milestone 2 of the project.
 * Add the name of every member of your team here.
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
      } else if( args.length == 3 && args[0].equals( "--run")){
      	 try{
	   System.out.println("--run here");
	   Parser.parse(Files.readString( Path.of( args[ 1 ] ) ) ).run(new Machine(new java.util.Scanner(System.in),new Bitmap()));

	 }catch(SyntaxError e ) {
	   System.out.println("error caught");
	   System.out.println(e.getMessage());
	 }
       }else {
	  System.out.println("***args[0]: " +args[0]);
     	  System.out.println("***args len: " + args.length);	  
         System.out.println( "usage: java Tiny --expr \"2 + ( 3 * 4 )\"" );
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
