import javafx.scene.canvas.GraphicsContext;

/**
 * Circle: a circle of a given radius centered on its position.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Circle extends Shape {
   private final double radius;

   public Circle( double x, double y, double radius, Rgba fill, Rgba stroke ) {
      super( x, y, fill, stroke );
      this.radius = radius;
   }

   public double getRadius( ) {
      return radius;
   }

   @Override
   public String name( ) {
      return "circle";
   }

   @Override
   public void draw( ) {
      System.out.println( "circle radius " + radius + " at " + point( x, y )
                          + " fill " + fill + " stroke " + stroke );
   }

   /** fillOval wants the top-left corner of the bounding box, not the
    *  center, so the corner is the center moved up and left by the radius. */
   @Override
   public void draw( GraphicsContext gc ) {
      double diameter = 2 * radius;
      gc.setFill( fill.toColor( ) );
      gc.setStroke( stroke.toColor( ) );
      gc.fillOval( x - radius, y - radius, diameter, diameter );
      gc.strokeOval( x - radius, y - radius, diameter, diameter );
   }

   @Override
   public double area( ) {
      return Math.PI * radius * radius;
   }

   @Override
   public boolean fitsIn( int width, int height ) {
      return onCanvas( x - radius, y - radius, width, height )
            && onCanvas( x + radius, y + radius, width, height );
   }

   @Override
   public boolean isEmpty( ) {
      return radius <= 0;
   }
}
