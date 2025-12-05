/**
 * BasicShape is an abstract class implementing BasicInterface.
 * Handles xAdj, yAdj, and the positioning logic for drawing shapes.
 * 
 * Author: Ellie Russo
 * Version: 1.0
 * Since: 12/4/2025
 */
public abstract class BasicShape implements BasicInterface {

    private int xAdj;
    private int yAdj;

    public BasicShape() {
        this(0, 0);
    }

    public BasicShape(int xAdj, int yAdj) {
        this.xAdj = xAdj;
        this.yAdj = yAdj;
    }

    public void setXAdj(int newXAdj) { xAdj = newXAdj; }

    public int getXAdj() { return xAdj; }

    public void setYAdj(int newYAdj) { yAdj = newYAdj; }

    public int getYAdj() { return yAdj; }

    @Override
    public void drawShapeOn() {
        // Move down by yAdj lines
        for (int i = 0; i < yAdj; i++)
            System.out.println();

        // Now draw the shape at the correct xAdj
        drawShape();
    }

    /** Abstract method for subclasses to implement shape drawing. */
    @Override
    public abstract void drawShape();

    /** Prints xAdj spaces */
    protected void drawXSpaces() {
        for (int i = 0; i < xAdj; i++)
            System.out.print(" ");
    }
}