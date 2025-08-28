package com.google.common.collect;

public final class o0 extends q0 {
    public final int f;
    public final CompactHashMap g;

    public o0(CompactHashMap compactHashMap0, int v) {
        this.f = v;
        this.g = compactHashMap0;
        super(compactHashMap0);
    }

    @Override  // com.google.common.collect.q0
    public final Object a(int v) {
        switch(this.f) {
            case 0: {
                return this.g.key(v);
            }
            case 1: {
                return new s0(this.g, v);
            }
            default: {
                return this.g.value(v);
            }
        }
    }
}

