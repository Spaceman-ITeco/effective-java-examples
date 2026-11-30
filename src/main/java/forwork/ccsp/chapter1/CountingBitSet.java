package forwork.ccsp.chapter1;

import java.util.BitSet;

/**
 * BitSet, который за O(1) сообщает:
 *  - trueCount()  Ч сколько битов установлено в true;
 *  - falseCount() Ч сколько битов в пределах текущей Ємкости (size()) равно false;
 *  - cardinality() Ч переопределЄн как синоним trueCount().
 *
 * ќдиночные операции (set/clear/flip одного бита) остаютс€ O(1).
 * ƒиапазонные операции и логические (and/or/xor/andNot) сто€т O(size()/64),
 * потому что дл€ точного пересчЄта используетс€ super.cardinality().
 */
public class CountingBitSet extends BitSet {

    private int trueCount;

    // ----------  онструкторы ----------

    public CountingBitSet() {
        super();
    }

    public CountingBitSet(int nbits) {
        super(nbits);
    }

    /**  опи€ другого CountingBitSet. */
    public CountingBitSet(CountingBitSet other) {
        super();
        super.or(other);              // обходим наш override
        this.trueCount = other.trueCount;
    }

    @Override
    public Object clone() {
        return new CountingBitSet(this);
    }

    // ---------- —чЄтчики ----------

    /** O(1): количество установленных битов. */
    @Override
    public int cardinality() {
        return trueCount;
    }

    /** —иноним cardinality() Ч дл€ нагл€дности. */
    public int trueCount() {
        return trueCount;
    }

    /** —колько битов в пределах size() равно false. */
    public int falseCount() {
        return size() - trueCount;
    }

    /** O(1): нет ли установленных битов. */
    @Override
    public boolean isEmpty() {
        return trueCount == 0;
    }

    // ---------- ќдиночные биты ----------

    @Override
    public void set(int bitIndex) {
        if (!super.get(bitIndex)) {
            trueCount++;
        }
        super.set(bitIndex);
    }

    @Override
    public void set(int bitIndex, boolean value) {
        // ¬ј∆Ќќ: BitSet.set(int,boolean) сам вызывает set(int)/clear(int),
        // поэтому вызываем наши перегрузки, а не super.
        if (value) set(bitIndex);
        else       clear(bitIndex);
    }

    @Override
    public void clear(int bitIndex) {
        if (super.get(bitIndex)) {
            trueCount--;
        }
        super.clear(bitIndex);
    }

    @Override
    public void flip(int bitIndex) {
        if (super.get(bitIndex)) trueCount--;
        else                     trueCount++;
        super.flip(bitIndex);
    }

    // ---------- ƒиапазоны ----------

    @Override
    public void set(int fromIndex, int toIndex) {
        int before = super.cardinality();
        super.set(fromIndex, toIndex);
        trueCount += super.cardinality() - before;
    }

    @Override
    public void set(int fromIndex, int toIndex, boolean value) {
        // BitSet.set(int,int,boolean) делегирует set(int,int)/clear(int,int),
        // поэтому идЄм через наши перегрузки.
        if (value) set(fromIndex, toIndex);
        else       clear(fromIndex, toIndex);
    }

    @Override
    public void clear(int fromIndex, int toIndex) {
        int before = super.cardinality();
        super.clear(fromIndex, toIndex);
        trueCount += super.cardinality() - before;
    }

    @Override
    public void clear() {
        super.clear();
        trueCount = 0;
    }

    @Override
    public void flip(int fromIndex, int toIndex) {
        int before = super.cardinality();
        super.flip(fromIndex, toIndex);
        trueCount += super.cardinality() - before;
    }

    // ---------- Ћогические операции ----------

    @Override
    public void and(BitSet set) {
        super.and(set);
        trueCount = super.cardinality();
    }

    @Override
    public void or(BitSet set) {
        super.or(set);
        trueCount = super.cardinality();
    }

    @Override
    public void xor(BitSet set) {
        super.xor(set);
        trueCount = super.cardinality();
    }

    @Override
    public void andNot(BitSet set) {
        super.andNot(set);
        trueCount = super.cardinality();
    }
}
