import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

/**
 * DefUseTest: Milestone 2. Statement numbering, the enclosing statement,
 * def and use sets, and the --defuse table. Supplied with the Final Project handout.
 */
public class DefUseTest {
   private static List<Stmt> rings( ) {
      return Parser.parse( Programs.RINGS ).statements( );
   }

   @Test
   public void statementsAreNumberedInOrderOfAppearanceBodiesIncluded( ) {
      List<Stmt> s = rings( );
      assertEquals( 11, s.size( ) );
      for ( int i = 0; i < s.size( ); i++ ) {
         assertEquals( i + 1, s.get( i ).getNumber( ) );
      }
      assertEquals( "while r > 0", s.get( 4 ).show( ) );
      assertEquals( "fill shade shade 255 100", s.get( 5 ).show( ) );
   }

   @Test
   public void aBodyStatementKnowsItsEnclosingStatement( ) {
      List<Stmt> s = rings( );
      assertNull( s.get( 0 ).getParent( ) );
      assertSame( s.get( 4 ), s.get( 5 ).getParent( ) );
      assertSame( s.get( 4 ), s.get( 8 ).getParent( ) );
      assertNull( s.get( 9 ).getParent( ) );
   }

   @Test
   public void nestedBodiesChainTheirParents( ) {
      List<Stmt> s = Parser.parse( Programs.NESTED ).statements( );
      assertEquals( 8, s.size( ) );
      assertEquals( "if x > 9", s.get( 4 ).show( ) );
      assertSame( s.get( 4 ), s.get( 5 ).getParent( ) );       // circle x 50 5 is inside the if
      assertSame( s.get( 2 ), s.get( 4 ).getParent( ) );       // the if is inside the while
      assertSame( s.get( 2 ), s.get( 6 ).getParent( ) );       // let i = i + 1 is inside the while
      assertNull( s.get( 7 ).getParent( ) );
   }

   @Test
   public void letAndReadDefineNothingElseDoes( ) {
      List<Stmt> s = rings( );
      assertNull( s.get( 0 ).def( ) );                 // size
      assertEquals( "n", s.get( 1 ).def( ) );          // read
      assertEquals( "r", s.get( 2 ).def( ) );          // let
      assertNull( s.get( 4 ).def( ) );                 // while
      assertNull( s.get( 6 ).def( ) );                 // circle
      assertNull( s.get( 10 ).def( ) );                // text
   }

   @Test
   public void useIsEveryVariableInTheExpressionConditionOrArguments( ) {
      List<Stmt> s = rings( );
      assertEquals( Set.of( ), s.get( 0 ).use( ) );
      assertEquals( Set.of( ), s.get( 1 ).use( ) );
      assertEquals( Set.of( "n" ), s.get( 2 ).use( ) );
      assertEquals( Set.of( "r" ), s.get( 4 ).use( ) );
      assertEquals( Set.of( "shade" ), s.get( 5 ).use( ) );
      assertEquals( Set.of( "r" ), s.get( 6 ).use( ) );
      assertEquals( Set.of( ), s.get( 10 ).use( ) );           // the words of a text are not variables
   }

   @Test
   public void theHandoutsDefUseTable( ) {
      String expected = "#   statement                 def     use\n"
         + "1   size 300 300              -       -\n"
         + "2   read n                    n       -\n"
         + "3   let r = n * 20            r       n\n"
         + "4   let shade = 0             shade   -\n"
         + "5   while r > 0               -       r\n"
         + "6   fill shade shade 255 100  -       shade\n"
         + "7   circle 150 150 r          -       r\n"
         + "8   let r = r - 20            r       r\n"
         + "9   let shade = shade + 40    shade   shade\n"
         + "10  stroke 200 0 0 100        -       -\n"
         + "11  text 120 290 n rings      -       -\n";
      assertEquals( expected, Tiny.defUseTable( rings( ) ) );
   }
   @Test
   public void ifAndWriteUseTheirVariablesAndDefineNothing( ) {
	   List<Stmt> s = Parser.parse( Programs.NESTED ).statements( );
	   assertEquals( Set.of( "x" ), s.get( 4 ).use( ) );
	   assertNull( s.get( 4 ).def( ) );
	   assertEquals( Set.of( "i" ), s.get( 7 ).use( ) );
	   assertNull( s.get( 7 ).def( ) );
   }

   // ---- added by the team (Spencer Brandon) ---------------------------------
   @Test
   public void aDrawingCommandUsesTheVariablesOfItsArgumentsInOrderOfAppearance( ) {
      String source = "let a = 1\nlet b = 2\nsize 100 100\n"
                    + "line 0 0 ( b + a ) a\ntext a ( b * 2 ) a b c\n";
      List<Stmt> s = Parser.parse( source ).statements( );
      assertEquals( 5, s.size( ) );
      assertNull( s.get( 3 ).def( ) );
      assertEquals( List.of( "b", "a" ), List.copyOf( s.get( 3 ).use( ) ) );    // b appears first
      assertNull( s.get( 4 ).def( ) );
      assertEquals( List.of( "a", "b" ), List.copyOf( s.get( 4 ).use( ) ) );    // c is only a word
      assertEquals( "4   line 0 0 ( b + a ) a      -       b, a\n", Tiny.defUseTable( s ).split( "(?<=\n)" )[ 4 ] );
   }
}
