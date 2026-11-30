package org.effectivejava.examples.chapter10.item75new;

public class IndexOutOfBoundsExceptionNew extends IndexOutOfBoundsException{

    int index;
    int lowerBound;
    int upperBound;
    /**
     * Constructs an IndexOutOfBoundsException.
     *
     * @param lowerBound the lowest legal index value
     * @param upperBound the highest legal index value plus one
     * @param index the actual index value
     */

    public IndexOutOfBoundsExceptionNew(int lowerBound, int upperBound,
                                     int index) {
// Generate a detail message that captures the failure
        super(String.format(
                "Lower bound: %d, Upper bound: %d, Index: %d",
                lowerBound, upperBound, index));
// Save failure information for programmatic access
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.index = index;
    }


}
