import javafx.scene.canvas.GraphicsContext;

/**
 * Rect: a rectangle whose top-left corner is its position.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Rect extends Shape {
   private final double width;
   private final double height;

   public Rect( double x, double y, double width, double height,
                Rgba fill, Rgba stroke ) {
      super( x, y, fill, stroke );
      this.width = width;
      this.height = height;
   }

   public double getWidth( ) {
      return width;
   }

   public double getHeight( ) {
      return height;
   }

   @Override
   public String name( ) {
      return "rectangle";
   }

   @Override
   public void draw( ) {
      System.out.println( "rectangle " + width + "x" + height + " at "
                          + point( x, y )
                          + " fill " + fill + " stroke " + stroke );
   }

   @Override
   public void draw( GraphicsContext gc ) {
      gc.setFill( fill.toColor( ) );
      gc.setStroke( stroke.toColor( ) );
      gc.fillRect( x, y, width, height );
      gc.strokeRect( x, y, width, height );
   }

   @Override
   public double area( ) {
      return width * height;
   }

   @Override
   public boolean fitsIn( int canvasWidth, int canvasHeight ) {
      return onCanvas( x, y, canvasWidth, canvasHeight )
            && onCanvas( x + width, y + height, canvasWidth, canvasHeight );
   }

   @Override
   public boolean isEmpty( ) {
      return width <= 0 || height <= 0;
   }
}
