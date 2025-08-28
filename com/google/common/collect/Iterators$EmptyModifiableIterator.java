package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Iterators.EmptyModifiableIterator extends Enum implements Iterator {
    private static final Iterators.EmptyModifiableIterator[] $VALUES;
    public static final enum Iterators.EmptyModifiableIterator INSTANCE;

    private static Iterators.EmptyModifiableIterator[] $values() [...] // Inlined contents

    static {
        Iterators.EmptyModifiableIterator.INSTANCE = new Iterators.EmptyModifiableIterator("INSTANCE", 0);
        Iterators.EmptyModifiableIterator.$VALUES = new Iterators.EmptyModifiableIterator[]{Iterators.EmptyModifiableIterator.INSTANCE};
    }

    private Iterators.EmptyModifiableIterator(String s, int v) {
        super(s, v);
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public Object next() {
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
        V6.i(false);
    }

    public static Iterators.EmptyModifiableIterator valueOf(String s) {
        return (Iterators.EmptyModifiableIterator)Enum.valueOf(Iterators.EmptyModifiableIterator.class, s);
    }

    public static Iterators.EmptyModifiableIterator[] values() {
        return (Iterators.EmptyModifiableIterator[])Iterators.EmptyModifiableIterator.$VALUES.clone();
    }
}

