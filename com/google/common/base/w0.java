package com.google.common.base;

import java.util.Iterator;

public final class w0 implements Iterable {
    public final CharSequence b;
    public final A0 c;

    public w0(A0 a00, CharSequence charSequence0) {
        super();
        this.c = a00;
        this.b = charSequence0;
    }

    @Override
    public Iterator iterator() {
        return this.c.c.iterator(this.c, this.b);
    }

    @Override
    public String toString() {
        Z z0 = Z.on(", ");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('[');
        StringBuilder stringBuilder1 = z0.appendTo(stringBuilder0, this);
        stringBuilder1.append(']');
        return stringBuilder1.toString();
    }
}

