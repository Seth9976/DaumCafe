package com.squareup.moshi;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

public final class g0 {
    public final ArrayList a;
    public final ArrayDeque b;
    public boolean c;
    public final h0 d;

    public g0(h0 h00) {
        super();
        this.d = h00;
        this.a = new ArrayList();
        this.b = new ArrayDeque();
    }

    public final IllegalArgumentException a(IllegalArgumentException illegalArgumentException0) {
        if(this.c) {
            return illegalArgumentException0;
        }
        this.c = true;
        ArrayDeque arrayDeque0 = this.b;
        if(arrayDeque0.size() == 1 && ((f0)arrayDeque0.getFirst()).b == null) {
            return illegalArgumentException0;
        }
        StringBuilder stringBuilder0 = new StringBuilder(illegalArgumentException0.getMessage());
        Iterator iterator0 = arrayDeque0.descendingIterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            stringBuilder0.append("\nfor ");
            stringBuilder0.append(((f0)object0).a);
            String s = ((f0)object0).b;
            if(s != null) {
                stringBuilder0.append(' ');
                stringBuilder0.append(s);
            }
        }
        return new IllegalArgumentException(stringBuilder0.toString(), illegalArgumentException0);
    }

    public final void b(boolean z) {
        this.b.removeLast();
        if(!this.b.isEmpty()) {
            return;
        }
        this.d.c.remove();
        if(z) {
            LinkedHashMap linkedHashMap0 = this.d.d;
            __monitor_enter(linkedHashMap0);
            try {
                int v = this.a.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    f0 f00 = (f0)this.a.get(v1);
                    C c0 = (C)this.d.d.put(f00.c, f00.d);
                    if(c0 != null) {
                        f00.d = c0;
                        this.d.d.put(f00.c, c0);
                    }
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(linkedHashMap0);
                throw throwable0;
            }
            __monitor_exit(linkedHashMap0);
        }
    }
}

