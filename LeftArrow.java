/**
 * LeftArrow draws a left-facing arrow with a tail and head.
 * 
 * Author: Ellie Russo
 * Version: 1.0
 * Since: 12/4/2025
 */
public class LeftArrow extends BasicShape implements ArrowInterface {

    private int tail;
    private int width;

    public LeftArrow() {
        this(0, 0, 5, 5);
    }

    public LeftArrow(int xAdj, int yAdj, int tail, int width) {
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

            // Arrow head
            if (row == mid) {
                System.out.print("<");
            } else if (row < mid) {
                System.out.print("/");
            } else {
                System.out.print("\\");
            }

            // Tail after head
            for (int i = 0; i < tail; i++)
                System.out.print("-");

            System.out.println();
        }
    }
}