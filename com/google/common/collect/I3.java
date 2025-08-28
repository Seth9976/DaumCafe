package com.google.common.collect;

import com.google.common.base.j0;
import java.util.AbstractList;

public final class i3 extends AbstractList {
    public final CharSequence b;

    public i3(CharSequence charSequence0) {
        super();
        this.b = charSequence0;
    }

    public Character get(int v) {
        j0.checkElementIndex(v, this.size());
        return Character.valueOf(this.b.charAt(v));
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override
    public int size() {
        return this.b.length();
    }
}

