//Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab

import java.util.List;
import java.util.ArrayList;

/**
 * Parser: turns Tiny text into a tree. Lab 13 writes the part that parses
 * one expression; Milestone 1 of the Final Project adds the statements.
 * Add the name of every member of your team here.
 */
public class Parser {
   	private String[] lines;
	private int currentLine = 0;
	private Tokenizer tokens;       // the tokens of the line being parsed
   	private int lineNumber = 0;     // for error messages; parse( ) will set it

   /** Parses one expression, given as text such as "2 + ( 3 * 4 )". */
   public static Expr parseExpression( String text ) {
      Parser parser = new Parser( );
      parser.tokens = new Tokenizer( text );
      Expr tree = parser.expression( );
      // Step 7: a token may be left over
      if (parser.tokens.hasNext()){
        throw new SyntaxError(parser.lineNumber, "unexpected '" + parser.tokens.peek() + "'");
      }
      return tree;
   }

   /** Parses a whole Tiny program. Milestone 1 of the Final Project. */
   public static Program parse( String source ) {
    Parser parser = new Parser( );

	// assigns the filtered lines and passes them to the body parser
    parser.lines = source.split("\\R");
    parser.currentLine = 0;

    List<Stmt> statements = parser.body(false);

    return new Program(statements);
   }

   private List<Stmt> body(boolean nested) {
    	List<Stmt> statements = new ArrayList<>();

    	while (currentLine < lines.length) {

        lineNumber = currentLine + 1;
	String currentText = lines[ currentLine ].trim();
        tokens = new Tokenizer(lines[currentLine]);
        currentLine++;

        
	// Skip blank lines and comments
	if (currentText.isEmpty() || currentText.startsWith("#")) {
    		continue;
	}

        String firstToken = tokens.next();

        switch (firstToken) {
            case "let":
		// checks if a name exists
		if( !tokens.hasNext() ) {
			throw new SyntaxError( lineNumber, "expected a variable name" );
		}

		// reads variable name
		String variableLet = tokens.next( );

		// check if the name is legal
		if( !isName( variableLet ) ) {
			throw new SyntaxError( lineNumber, "expected a valid variable name" );
		}
		
		// ensures an = sign and value
		if( !tokens.hasNext( ) || !tokens.next().equals( "=" ) ) {
			throw new SyntaxError( lineNumber, "expected '='" );
		}

		// gathers the assigned value
		Expr letValue = expression( );

		// uses the let statment
                statements.add( new LetStmt( variableLet, letValue ) );
                break;

            case "read":
		// checks if a name exists
		if( !tokens.hasNext() ) {
			throw new SyntaxError( lineNumber, "expected a variable name" );
		}

		// reads variable
		String variableRead = tokens.next( );

		// check if the name is legal
		if( !isName( variableRead ) ) {
			throw new SyntaxError( lineNumber, "expected a valid variable name" );
		}

		// uses the read statment
                statements.add( new ReadStmt( variableRead ) );
               break;

            case "write":
		Expr expressionWrite = expression( );

                statements.add( new WriteStmt( expressionWrite ) );
                break;

            case "if":
		// parses condition of if statment
                Expr conditionIf = expression( );

		// checks that the statment has a close
		if ( !tokens.hasNext() || !tokens.next().equals( "then" ) ) {
			throw new SyntaxError( lineNumber, "expected 'then'" );
		}	
		
		// recursivly parses the body of the statement
		List<Stmt> ifBody = body( true );

		// uses gathered parts to construct the if statment
		statements.add( new IfStmt( conditionIf, ifBody ) );
                break;

            case "while":
		// same as if
        	Expr conditionWhile = expression( );

			if ( !tokens.hasNext() || !tokens.next().equals( "do" ) ) {
    				throw new SyntaxError( lineNumber, "expected 'do'" );
			}		

		List<Stmt> whileBody = body( true );

		statements.add( new WhileStmt( conditionWhile, whileBody ) );	
                break;

            // ---- Part C: the drawing commands ----
            case "size":
		statements.add(parseDraw(firstToken));
		System.out.println("SIZE CASE**");
		break;
            case "fill":
		statements.add(parseDraw(firstToken));
		break;
            case "stroke":
		statements.add(parseDraw(firstToken));
		break;
            case "line":
		statements.add(parseDraw(firstToken));
		break;
            case "circle":
		statements.add(parseDraw(firstToken));
		break;
            case "rectangle":
		statements.add(parseDraw(firstToken));
		break;
            case "polygon":
                statements.add( parseDraw( firstToken ) );
                break;

            case "text":
                statements.add( parseText( ) );
                break;

            case "end":
                if (nested) {
                    return statements;
                }
                throw new SyntaxError(lineNumber, "unexpected 'end'");

            default:
                throw new SyntaxError(lineNumber,
                    "unknown statement '" + firstToken + "'");
        }
    }

    if (nested) {
        throw new SyntaxError(lineNumber, "expected 'end'");
    }

    return statements;
}

   // ---- Part C: the drawing commands -------------------------------------

   /**
    * Parses one of the seven word-plus-arguments commands. Called after the
    * command word has been taken. Every argument is one operand. size takes
    * 2 arguments, circle 3, and fill, stroke, line, and rectangle 4. A
    * polygon takes three or more whole points, two operands each.
    */
   private Stmt parseDraw( String word ) {
      List<Expr> arguments = new ArrayList<>( );

      if ( word.equals( "polygon" ) ) {
         // every operand left on the line, then count them
         while ( tokens.hasNext( ) ) {
            arguments.add( operand( ) );
         }
         if ( arguments.size( ) < 6 ) {
            throw new SyntaxError( lineNumber, "expected three or more points for 'polygon'" );
         }
         if ( arguments.size( ) % 2 != 0 ) {
            throw new SyntaxError( lineNumber, "expected a y for the last point of 'polygon'" );
         }
         return new DrawStmt( word, arguments );
      }

      int count;
      if ( word.equals( "size" ) ) {
         count = 2;
      } else if ( word.equals( "circle" ) ) {
         count = 3;
      } else {
         count = 4;      // fill, stroke, line, rectangle
      }

      for ( int i = 0; i < count; i++ ) {
         if ( !tokens.hasNext( ) ) {
            throw new SyntaxError( lineNumber, "expected " + count + " arguments for '" + word + "'" );
         }
         arguments.add( operand( ) );
      }

      // end-of-line check: nothing may follow the last argument
      if ( tokens.hasNext( ) ) {
         throw new SyntaxError( lineNumber,
               "expected " + count + " arguments for '" + word + "', found '" + tokens.peek( ) + "'" );
      }
      return new DrawStmt( word, arguments );
   }
    /* Two operands, then one or more words. Every remaining token is a
    * word, whatever it looks like, and the words are joined by one space.
    * The words run to the end of the line, so no token can be left over.
    */
   private Stmt parseText( ) {
      if ( !tokens.hasNext( ) ) {
         throw new SyntaxError( lineNumber, "expected x and y for 'text'" );
      }
      Expr x = operand( );

      if ( !tokens.hasNext( ) ) {
         throw new SyntaxError( lineNumber, "expected y for 'text'" );
      }
      Expr y = operand( );

      if ( !tokens.hasNext( ) ) {
         throw new SyntaxError( lineNumber, "expected at least one word for 'text'" );
      }
      StringBuilder words = new StringBuilder( tokens.next( ) );
      while ( tokens.hasNext( ) ) {
         words.append( " " ).append( tokens.next( ) );
      }
      return new TextStmt( x, y, words.toString( ) );
   }

   // ---- Steps 4 and 6: operand ::= NUMBER | IDENT | "(" expression ")" ---

   private Expr operand( ) {
      if ( !tokens.hasNext( ) ) {
         throw new SyntaxError( lineNumber, "the expression ends too soon" );
      }
      String token = tokens.next( );
      // YOUR CODE HERE (Step 6): the token is "("
      if (token.equals("(")){
        Expr parentheTree = expression();
        if (!tokens.hasNext()){
	  throw new SyntaxError( lineNumber, "Expected ')'");
	}
	if (!tokens.next().equals(")")){
	  throw new SyntaxError(lineNumber, "Expected ')'");
	}
	return parentheTree;
      }
      if ( Tokenizer.isNumber( token ) ) {
         return new NumberExpr( token );
      }
      if ( isName( token ) ) {
         return new VarExpr( token );
      }
      throw new SyntaxError( lineNumber,
            "'" + token + "' is not a number, a name, or '('" );
   }

   // ---- Step 5: expression ::= operand ( operator operand )* -------------

   private Expr expression( ) {
            Expr left = operand();
	    while (tokens.hasNext() && isOperator(tokens.peek())){
	      String operator = tokens.next();
	      Expr right = operand();
	      left = new BinaryExpr(left,operator,right);
	    }
      	    return left;
   }

   // ---- given: what kind of token is this? --------------------------------

   /** True for the seven operators of Tiny. */
   private static boolean isOperator( String token ) {
      return token.equals( "+" ) || token.equals( "-" ) || token.equals( "*" )
          || token.equals( "/" ) || token.equals( "<" ) || token.equals( ">" )
          || token.equals( "==" );
   }

   /** True for the words that Tiny keeps for itself. */
   private static boolean isKeyword( String token ) {
      return List.of( "let", "read", "write", "if", "then", "while", "do", "end",
                      "size", "fill", "stroke", "line", "circle", "rectangle",
                      "polygon", "text" ).contains( token );
   }

   /** True for a variable name: a letter, then letters, digits, or underscores; not a keyword. */
   private static boolean isName( String token ) {
      if ( token.isEmpty( ) || isKeyword( token ) || !Character.isLetter( token.charAt( 0 ) ) ) {
         return false;
      }
      for ( int i = 0; i < token.length( ); i++ ) {
         char c = token.charAt( i );
         if ( !Character.isLetterOrDigit( c ) && c != '_' ) {
            return false;
         }
      }
      return true;
   }
}
