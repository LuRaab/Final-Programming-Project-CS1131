/**
 * Shape: the root of the shape hierarchy. Every shape has a position and
 * two colors, the fill and the stroke that were current when it was read.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public abstract class Shape implements Drawable {
   protected final double x;
   protected final double y;
   protected final Rgba fill;
   protected final Rgba stroke;

   public Shape( double x, double y, Rgba fill, Rgba stroke ) {
      this.x = x;
      this.y = y;
      this.fill = fill;
      this.stroke = stroke;
   }

   public double getX( ) {
      return x;
   }

   public double getY( ) {
      return y;
   }

   public Rgba getFill( ) {
      return fill;
   }

   public Rgba getStroke( ) {
      return stroke;
   }

   /** The word the plan and the warnings use for this kind of shape. */
   public abstract String name( );

   /** The area the shape covers. */
   public abstract double area( );

   /** True when the whole shape lies on a canvas of this size. */
   public abstract boolean fitsIn( int width, int height );

   /** True when the shape has no size, so there is nothing to draw. */
   public abstract boolean isEmpty( );

   /** True when one point lies on a canvas of this size. */
   protected static boolean onCanvas( double px, double py,
                                      int width, int height ) {
      return px >= 0 && px <= width && py >= 0 && py <= height;
   }

   /** A point the way the plan prints it: (x,y). */
   protected static String point( double px, double py ) {
      return "(" + px + "," + py + ")";
   }
}
