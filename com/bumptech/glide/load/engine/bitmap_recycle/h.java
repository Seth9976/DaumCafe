package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.HashMap;

public final class h {
    public final g a;
    public final HashMap b;

    public h() {
        super();
        this.a = new g(null);
        this.b = new HashMap();
    }

    public Object get(q q0) {
        HashMap hashMap0 = this.b;
        g g0 = (g)hashMap0.get(q0);
        if(g0 == null) {
            g0 = new g(q0);
            hashMap0.put(q0, g0);
        }
        else {
            q0.offer();
        }
        g0.d.c = g0.c;
        g0.c.d = g0.d;
        g0.d = this.a;
        g g1 = this.a.c;
        g0.c = g1;
        g1.d = g0;
        g0.d.c = g0;
        return g0.removeLast();
    }

    public void put(q q0, Object object0) {
        HashMap hashMap0 = this.b;
        g g0 = (g)hashMap0.get(q0);
        if(g0 == null) {
            g0 = new g(q0);
            g0.d = g0;
            g0.d = this.a.d;
            g0.c = this.a;
            this.a.d = g0;
            g0.d.c = g0;
            hashMap0.put(q0, g0);
        }
        else {
            q0.offer();
        }
        g0.add(object0);
    }

    public Object removeLast() {
        g g0 = this.a;
        for(g g1 = g0.d; !g1.equals(g0); g1 = g1.d) {
            Object object0 = g1.removeLast();
            if(object0 != null) {
                return object0;
            }
            g1.d.c = g1.c;
            g1.c.d = g1.d;
            this.b.remove(g1.a);
            g1.a.offer();
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GroupedLinkedMap( ");
        g g0 = this.a;
        g g1 = g0.c;
        boolean z;
        for(z = false; !g1.equals(g0); z = true) {
            stringBuilder0.append('{');
            stringBuilder0.append(g1.a);
            stringBuilder0.append(':');
            stringBuilder0.append(g1.size());
            stringBuilder0.append("}, ");
            g1 = g1.c;
        }
        if(z) {
            stringBuilder0.delete(stringBuilder0.length() - 2, stringBuilder0.length());
        }
        stringBuilder0.append(" )");
        return stringBuilder0.toString();
    }
}

