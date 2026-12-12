import javafx.scene.canvas.GraphicsContext;

/**
 * Polygon: a closed polygon through three or more points. Its position
 * is its first point.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Polygon extends Shape {
   private final double[] xs;
   private final double[] ys;

   public Polygon( double[] xs, double[] ys, Rgba fill, Rgba stroke ) {
      super( xs[0], ys[0], fill, stroke );
      this.xs = xs.clone( );
      this.ys = ys.clone( );
   }

   public double[] getXs( ) {
      return xs.clone( );
   }

   public double[] getYs( ) {
      return ys.clone( );
   }

   public int getPointCount( ) {
      return xs.length;
   }

   @Override
   public String name( ) {
      return "polygon";
   }

   @Override
   public void draw( ) {
      System.out.println( "polygon with " + xs.length + " points from "
                          + point( x, y )
                          + " fill " + fill + " stroke " + stroke );
   }

   @Override
   public void draw( GraphicsContext gc ) {
      gc.setFill( fill.toColor( ) );
      gc.setStroke( stroke.toColor( ) );
      gc.fillPolygon( xs, ys, xs.length );
      gc.strokePolygon( xs, ys, xs.length );
   }

   /** The shoelace formula: half the sum of the cross products of each
    *  point with the next one, going once around the polygon. */
   @Override
   public double area( ) {
      double sum = 0;
      for ( int i = 0; i < xs.length; i++ ) {
         int next = ( i + 1 ) % xs.length;
         sum += xs[i] * ys[next] - xs[next] * ys[i];
      }
      return Math.abs( sum ) / 2;
   }

   @Override
   public boolean fitsIn( int width, int height ) {
      for ( int i = 0; i < xs.length; i++ ) {
         if ( !onCanvas( xs[i], ys[i], width, height ) ) {
            return false;
         }
      }
      return true;
   }

   /** Points that all sit on one line (or one spot) enclose nothing. */
   @Override
   public boolean isEmpty( ) {
      return area( ) == 0;
   }
}
