import javafx.scene.canvas.GraphicsContext;

/**
 * Drawable: anything that can describe how it is drawn, as a line of the
 * render plan or as pixels on a JavaFX canvas.
 *
 * From Spencer Brandon's Midterm (the Sketch interpreter), copied into the
 * Final Project unchanged apart from this comment.
 * Team: Aydan Unrath, Sam Bacon, Spencer Brandon, Lucas Raab.
 */
public interface Drawable {
   /** Print this object's line of the render plan on System.out. */
   void draw( );

   /** Draw this object on a canvas through its graphics context. */
   void draw( GraphicsContext gc );
}
