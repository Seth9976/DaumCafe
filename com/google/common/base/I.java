package com.google.common.base;

import java.util.BitSet;

public final class i extends y {
    public final BitSet c;

    public i(BitSet bitSet0, String s) {
        super(s);
        if(bitSet0.length() + 0x40 < bitSet0.size()) {
            bitSet0 = (BitSet)bitSet0.clone();
        }
        this.c = bitSet0;
    }

    @Override  // com.google.common.base.H
    public final void d(BitSet bitSet0) {
        bitSet0.or(this.c);
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return this.c.get(((int)c));
    }
}

