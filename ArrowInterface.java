/**
 * ArrowInterface defines additional methods needed for arrow-type shapes
 * such as setting arrow dimensions.
 * 
 * Author: Ellie Russo
 * Version: 1.0
 * Since: 12/4/2025
 */
public interface ArrowInterface {

    /**
     * Sets the tail length and width of the arrow.
     * @param newTail the new tail length
     * @param newWidth the new width (must become odd if even)
     */
    void setArrowDim(int newTail, int newWidth);
}