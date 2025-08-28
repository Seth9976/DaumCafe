package com.google.common.collect;

import java.util.Iterator;

public final class j1 extends m1 {
    public final Iterable c;

    public j1(Iterable iterable0) {
        this.c = iterable0;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.concat(S2.transform(this.c.iterator(), new r2()));  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

