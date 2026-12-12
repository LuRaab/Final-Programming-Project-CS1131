import javafx.scene.paint.Color;

/**
 * Rgba: a color as four numbers. Red, green, and blue run from 0 to 255
 * and the opacity runs from 0.0 (invisible) to 1.0 (solid).
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public class Rgba {
   private final int red;
   private final int green;
   private final int blue;
   private final double opacity;

   public Rgba( int red, int green, int blue, double opacity ) {
      this.red = red;
      this.green = green;
      this.blue = blue;
      this.opacity = opacity;
   }

   public int getRed( ) {
      return red;
   }

   public int getGreen( ) {
      return green;
   }

   public int getBlue( ) {
      return blue;
   }

   public double getOpacity( ) {
      return opacity;
   }

   /** This color as a JavaFX Color, for drawing. */
   public Color toColor( ) {
      return Color.rgb( red, green, blue, opacity );
   }

   /** The four numbers in parentheses, as the render plan prints them. */
   @Override
   public String toString( ) {
      return "(" + red + "," + green + "," + blue + "," + opacity + ")";
   }
}
