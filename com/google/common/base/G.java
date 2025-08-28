package com.google.common.base;

import java.util.Arrays;
import java.util.BitSet;

public final class g extends H {
    public final char[] b;

    public g(CharSequence charSequence0) {
        super();
        char[] arr_c = charSequence0.toString().toCharArray();
        this.b = arr_c;
        Arrays.sort(arr_c);
    }

    @Override  // com.google.common.base.H
    @Deprecated
    public boolean apply(Object object0) {
        return super.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        char[] arr_c = this.b;
        for(int v = 0; v < arr_c.length; ++v) {
            bitSet0.set(((int)arr_c[v]));
        }
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return Arrays.binarySearch(this.b, c) >= 0;
    }

    @Override  // com.google.common.base.H
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CharMatcher.anyOf(\"");
        char[] arr_c = this.b;
        for(int v = 0; v < arr_c.length; ++v) {
            stringBuilder0.append(H.a(arr_c[v]));
        }
        stringBuilder0.append("\")");
        return stringBuilder0.toString();
    }
}

