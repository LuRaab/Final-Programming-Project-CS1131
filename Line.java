import javafx.scene.canvas.GraphicsContext;

/**
 * Line: a line from its position to a second end point, drawn in the
 * stroke color. A line has no inside, so its fill is never used.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Line extends Shape {
   private final double x2;
   private final double y2;

   public Line( double x1, double y1, double x2, double y2,
                Rgba fill, Rgba stroke ) {
      super( x1, y1, fill, stroke );
      this.x2 = x2;
      this.y2 = y2;
   }

   public double getX2( ) {
      return x2;
   }

   public double getY2( ) {
      return y2;
   }

   @Override
   public String name( ) {
      return "line";
   }

   @Override
   public void draw( ) {
      System.out.println( "line from " + point( x, y ) + " to "
                          + point( x2, y2 ) + " stroke " + stroke );
   }

   @Override
   public void draw( GraphicsContext gc ) {
      gc.setStroke( stroke.toColor( ) );
      gc.strokeLine( x, y, x2, y2 );
   }

   @Override
   public double area( ) {
      return 0;
   }

   @Override
   public boolean fitsIn( int width, int height ) {
      return onCanvas( x, y, width, height )
            && onCanvas( x2, y2, width, height );
   }

   /** A line from a point to itself has no length. */
   @Override
   public boolean isEmpty( ) {
      return x == x2 && y == y2;
   }
}
