/**
 * Driver class to test all arrow classes.
 * 
 * Author: Ellie Russo
 * Version: 1.0
 * Since: 12/4/2025
 */
public class ArrowDemo {

    public static void main(String[] args) {

        // a. Default RightArrow
        RightArrow right1 = new RightArrow();

        // b. Draw
        right1.drawShapeOn();

        // c. Set xAdj = 10
        right1.setXAdj(10);

        // d. Draw again
        right1.drawShapeOn();

        // e. Set yAdj = 5
        right1.setYAdj(5);

        // f. Draw again
        right1.drawShapeOn();

        // g. Adjust tail=10, width=15
        right1.setArrowDim(10, 15);

        // h. Draw
        right1.drawShapeOn();

        // i. Second RightArrow
        RightArrow right2 = new RightArrow(5, 10, 15, 14);

        // j. Draw
        right2.drawShapeOn();

        // k. LeftArrow with values
        LeftArrow left1 = new LeftArrow(13, 0, 15, 15);

        // l. Draw
        left1.drawShapeOn();

        // m. Adjust tail=10, width=10
        left1.setArrowDim(10, 10);

        // n. Draw
        left1.drawShapeOn();

        // o. Set xAdj = 5
        left1.setXAdj(5);

        // p. Draw
        left1.drawShapeOn();

        // q. Set yAdj = 5
        left1.setYAdj(5);

        // r. Draw
        left1.drawShapeOn();

        // s. Default LeftArrow
        LeftArrow left2 = new LeftArrow();

        // t. Draw
        left2.drawShapeOn();
    }
}