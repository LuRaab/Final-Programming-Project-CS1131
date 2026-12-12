import javafx.scene.canvas.GraphicsContext;

/**
 * Text: a string written at its position in the stroke color.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Text extends Shape {
   private final String text;

   public Text( double x, double y, String text, Rgba fill, Rgba stroke ) {
      super( x, y, fill, stroke );
      this.text = text;
   }

   public String getText( ) {
      return text;
   }

   @Override
   public String name( ) {
      return "text";
   }

   @Override
   public void draw( ) {
      System.out.println( "text \"" + text + "\" at " + point( x, y )
                          + " stroke " + stroke );
   }

   /** Text is written with the pen, so the stroke color is its fill. */
   @Override
   public void draw( GraphicsContext gc ) {
      gc.setFill( stroke.toColor( ) );
      gc.fillText( text, x, y );
   }

   @Override
   public double area( ) {
      return 0;
   }

   /** Only the anchor point is checked; the width depends on the font. */
   @Override
   public boolean fitsIn( int width, int height ) {
      return onCanvas( x, y, width, height );
   }

   @Override
   public boolean isEmpty( ) {
      return text.isEmpty( );
   }
}
