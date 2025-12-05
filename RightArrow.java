/**
 * RightArrow draws a right-facing arrow with a tail and head.
 * 
 * Author: Ellie Russo
 * Version: 1.0
 * Since: 12/4/2025
 */
public class RightArrow extends BasicShape implements ArrowInterface {

    private int tail;
    private int width;

    public RightArrow() {
        this(0, 0, 5, 5);
    }

    public RightArrow(int xAdj, int yAdj, int tail, int width) {
        super(xAdj, yAdj);
        setArrowDim(tail, width);
    }

    @Override
    public void setArrowDim(int newTail, int newWidth) {
        tail = newTail;
        width = (newWidth % 2 == 0) ? newWidth + 1 : newWidth;
    }

    @Override
    public void drawShape() {
        int mid = width / 2;

        for (int row = 0; row < width; row++) {
            drawXSpaces();

            // Draw the tail
            for (int i = 0; i < tail; i++)
                System.out.print("-");

            // Arrow head
            if (row == mid) {
                System.out.println(">");
            } else if (row < mid) {
                System.out.println("\\");
            } else {
                System.out.println("/");
            }
        }
    }
}