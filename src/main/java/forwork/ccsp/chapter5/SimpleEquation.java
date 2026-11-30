package forwork.ccsp.chapter5;

import java.util.random.RandomGenerator;

public final class SimpleEquation {

  public static final int BITS_PER_VAR = 4;                 // 0..15
  public static final int LENGTH = BITS_PER_VAR * 2;        // 8 бит всего
  public static final int X_START = 0;
  public static final int Y_START = BITS_PER_VAR;

  private SimpleEquation() {}

  /** Создать случайную хромосому, "понимающую" уравнение. */
  public static BitString randomInstance(RandomGenerator rng) {
    return new BitString(LENGTH, SimpleEquation::fitness, rng);
  }

  /** f(x, y) = 6x ? x? + 4y ? y?. */
  public static double fitness(BitString bs) {
    int x = bs.decodeInt(X_START, X_START + BITS_PER_VAR);
    int y = bs.decodeInt(Y_START, Y_START + BITS_PER_VAR);
    return 6 * x - x * x + 4 * y - y * y;
  }

  public static int x(BitString bs) {
    return bs.decodeInt(X_START, X_START + BITS_PER_VAR);
  }

  public static int y(BitString bs) {
    return bs.decodeInt(Y_START, Y_START + BITS_PER_VAR);
  }

  public static String describe(BitString bs) {
    return String.format("x=%d, y=%d ? f=%s (bits=%s)",
            x(bs), y(bs), fitness(bs), bs);
  }
}