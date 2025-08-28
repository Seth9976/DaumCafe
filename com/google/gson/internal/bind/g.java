package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import net.daum.android.cafe.widget.errorlayout.d;
import v6.c;

public final class g extends c {
    public final ArrayList n;
    public String o;
    public i p;
    public static final f q;
    public static final m r;

    static {
        g.q = new f();
        g.r = new m("closed");
    }

    public g() {
        super(g.q);
        this.n = new ArrayList();
        this.p = j.INSTANCE;
    }

    @Override  // v6.c
    public c beginArray() {
        com.google.gson.f f0 = new com.google.gson.f();
        this.h(f0);
        this.n.add(f0);
        return this;
    }

    @Override  // v6.c
    public c beginObject() {
        k k0 = new k();
        this.h(k0);
        this.n.add(k0);
        return this;
    }

    @Override  // v6.c
    public void close() {
        ArrayList arrayList0 = this.n;
        if(!arrayList0.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList0.add(g.r);
    }

    @Override  // v6.c
    public c endArray() {
        ArrayList arrayList0 = this.n;
        if(arrayList0.isEmpty() || this.o != null || !(this.g() instanceof com.google.gson.f)) {
            throw new IllegalStateException();
        }
        arrayList0.remove(arrayList0.size() - 1);
        return this;
    }

    @Override  // v6.c
    public c endObject() {
        ArrayList arrayList0 = this.n;
        if(arrayList0.isEmpty() || this.o != null || !(this.g() instanceof k)) {
            throw new IllegalStateException();
        }
        arrayList0.remove(arrayList0.size() - 1);
        return this;
    }

    @Override  // v6.c
    public void flush() {
    }

    public final i g() {
        return (i)d.b(this.n, 1);
    }

    public i get() {
        ArrayList arrayList0 = this.n;
        if(!arrayList0.isEmpty()) {
            throw new IllegalStateException("Expected one JSON element but was " + arrayList0);
        }
        return this.p;
    }

    public final void h(i i0) {
        if(this.o != null) {
            if(!i0.isJsonNull() || this.getSerializeNulls()) {
                ((k)this.g()).add(this.o, i0);
            }
            this.o = null;
            return;
        }
        if(this.n.isEmpty()) {
            this.p = i0;
            return;
        }
        i i1 = this.g();
        if(!(i1 instanceof com.google.gson.f)) {
            throw new IllegalStateException();
        }
        ((com.google.gson.f)i1).add(i0);
    }

    @Override  // v6.c
    public c jsonValue(String s) {
        throw new UnsupportedOperationException();
    }

    @Override  // v6.c
    public c name(String s) {
        Objects.requireNonNull(s, "name == null");
        if(this.n.isEmpty() || this.o != null || !(this.g() instanceof k)) {
            throw new IllegalStateException();
        }
        this.o = s;
        return this;
    }

    @Override  // v6.c
    public c nullValue() {
        this.h(j.INSTANCE);
        return this;
    }

    @Override  // v6.c
    public c value(double f) {
        if(!this.isLenient() && (Double.isNaN(f) || Double.isInfinite(f))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + f);
        }
        this.h(new m(f));
        return this;
    }

    @Override  // v6.c
    public c value(float f) {
        if(!this.isLenient() && (Float.isNaN(f) || Float.isInfinite(f))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + f);
        }
        this.h(new m(f));
        return this;
    }

    @Override  // v6.c
    public c value(long v) {
        this.h(new m(v));
        return this;
    }

    @Override  // v6.c
    public c value(Boolean boolean0) {
        if(boolean0 == null) {
            return this.nullValue();
        }
        this.h(new m(boolean0));
        return this;
    }

    @Override  // v6.c
    public c value(Number number0) {
        if(number0 == null) {
            return this.nullValue();
        }
        if(!this.isLenient()) {
            double f = number0.doubleValue();
            if(Double.isNaN(f) || Double.isInfinite(f)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number0);
            }
        }
        this.h(new m(number0));
        return this;
    }

    @Override  // v6.c
    public c value(String s) {
        if(s == null) {
            return this.nullValue();
        }
        this.h(new m(s));
        return this;
    }

    @Override  // v6.c
    public c value(boolean z) {
        this.h(new m(Boolean.valueOf(z)));
        return this;
    }
}

