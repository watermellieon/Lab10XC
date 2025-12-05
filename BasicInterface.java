/**
 * BasicInterface defines fundamental shape operations such as adjusting
 * horizontal and vertical offsets (xAdj and yAdj), and drawing a shape.
 * 
 * Author: Ellie Russo
 * Version: 1.0
 * Since: 12/4/2025
 */
public interface BasicInterface {

    /** Sets the horizontal adjustment for the shape. */
    void setXAdj(int newXAdj);

    /** Returns the horizontal adjustment. */
    int getXAdj();

    /** Sets the vertical adjustment for the shape. */
    void setYAdj(int newYAdj);

    /** Returns the vertical adjustment. */
    int getYAdj();

    /**
     * Draws the shape on the console while applying yAdj (lines down)
     * and xAdj (spaces to the right).
     */
    void drawShapeOn();

    /** Draws the actual shape starting at xAdj (handled in drawShapeOn). */
    void drawShape();
}