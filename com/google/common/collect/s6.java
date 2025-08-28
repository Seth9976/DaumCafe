package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;

public final class S6 extends i7 {
    public final int c;
    public final Collection d;

    public S6(Collection collection0, Iterator iterator0, int v) {
        this.c = v;
        this.d = collection0;
        super(iterator0);
    }

    @Override  // com.google.common.collect.i7
    public final Object a(Object object0) {
        switch(this.c) {
            case 0: {
                return new R6(this, ((Map.Entry)object0));
            }
            case 1: {
                return V6.c(((Synchronized.SynchronizedAsMapValues)this.d).mutex, ((Collection)object0));
            }
            default: {
                return new s4(this, ((Map.Entry)object0));
            }
        }
    }
}

