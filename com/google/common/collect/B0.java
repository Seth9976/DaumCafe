package com.google.common.collect;

public final class b0 extends a0 {
    public final int c;
    public final int d;
    public final ArrayTable e;

    public b0(ArrayTable arrayTable0, int v, int v1) {
        this.c = v1;
        if(v1 != 1) {
            this.e = arrayTable0;
            super(arrayTable0.rowKeyToIndex);
            this.d = v;
            return;
        }
        this.e = arrayTable0;
        super(arrayTable0.columnKeyToIndex);
        this.d = v;
    }

    @Override  // com.google.common.collect.a0
    public final String b() {
        return this.c == 0 ? "Row" : "Column";
    }

    @Override  // com.google.common.collect.a0
    public final Object c(int v) {
        return this.c == 0 ? this.e.at(v, this.d) : this.e.at(this.d, v);
    }

    @Override  // com.google.common.collect.a0
    public final Object d(int v, Object object0) {
        return this.c == 0 ? this.e.set(v, this.d, object0) : this.e.set(this.d, v, object0);
    }
}

