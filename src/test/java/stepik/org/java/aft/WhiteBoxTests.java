package stepik.org.java.aft;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class WhiteBoxTests {

    @Test
    void testClassifyNegative()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertEquals("negative",whiteBox.classify(-1));
    }

    @Test
    void testClassifyZero()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertEquals("zero",whiteBox.classify(0));
    }

    @Test
    void testClassifyPozitive()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertEquals("positive",whiteBox.classify(1));
    }

    @Test
    void testDivizionByZero()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertThrows(ArithmeticException.class, () -> {
            whiteBox.safeDivide(1, 0);
        });
    }
    @Test
    void testWhiteBoxTrue()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertTrue(whiteBox.whiteBox(true, true, false));
    }

    @Test
    void testWhiteBoxAdminFalse()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertTrue(whiteBox.whiteBox(false, true, true));
    }

    @Test
    void testWhiteBoxFalse()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertFalse(whiteBox.whiteBox(false, false, false));
    }

    @Test
    void testWhiteBoxAccessFalse()
    {
        WhiteBox whiteBox = new WhiteBox();
        assertFalse(whiteBox.whiteBox(true, false, false));
    }


}
