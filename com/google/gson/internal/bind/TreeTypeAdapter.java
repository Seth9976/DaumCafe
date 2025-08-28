package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.internal.O;
import com.google.gson.o;
import com.google.gson.v;
import u6.a;
import v6.b;
import v6.c;

public final class TreeTypeAdapter extends SerializationDelegatingTypeAdapter {
    static final class SingleTypeFactory implements v {
        public final a b;
        public final boolean c;
        public final Class d;
        public final h e;

        public SingleTypeFactory(Object object0, a a0, boolean z, Class class0) {
            super();
            h h0 = object0 instanceof h ? ((h)object0) : null;
            this.e = h0;
            com.google.gson.internal.a.checkArgument(h0 != null);
            this.b = a0;
            this.c = z;
            this.d = class0;
        }

        @Override  // com.google.gson.v
        public TypeAdapter create(d d0, a a0) {
            boolean z;
            a a1 = this.b;
            if(a1 == null) {
                z = this.d.isAssignableFrom(a0.getRawType());
            }
            else if(!a1.equals(a0) && (!this.c || a1.getType() != a0.getRawType())) {
                z = false;
            }
            else {
                z = true;
            }
            return z ? new TreeTypeAdapter(null, this.e, d0, a0, this) : null;
        }
    }

    public final h a;
    public final d b;
    public final a c;
    public final v d;
    public final k e;
    public final boolean f;
    public volatile TypeAdapter g;

    public TreeTypeAdapter(o o0, h h0, d d0, a a0, v v0) {
        this(o0, h0, d0, a0, v0, true);
    }

    public TreeTypeAdapter(o o0, h h0, d d0, a a0, v v0, boolean z) {
        super();
        this.e = new k(this);
        this.a = h0;
        this.b = d0;
        this.c = a0;
        this.d = v0;
        this.f = z;
    }

    public final TypeAdapter a() {
        TypeAdapter typeAdapter0 = this.g;
        if(typeAdapter0 == null) {
            typeAdapter0 = this.b.getDelegateAdapter(this.d, this.c);
            this.g = typeAdapter0;
        }
        return typeAdapter0;
    }

    @Override  // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public TypeAdapter getSerializationDelegate() {
        return this.a();
    }

    public static v newFactory(a a0, Object object0) {
        return new SingleTypeFactory(object0, a0, false, null);
    }

    public static v newFactoryWithMatchRawType(a a0, Object object0) {
        return a0.getType() == a0.getRawType() ? new SingleTypeFactory(object0, a0, true, null) : new SingleTypeFactory(object0, a0, false, null);
    }

    public static v newTypeHierarchyFactory(Class class0, Object object0) {
        return new SingleTypeFactory(object0, null, false, class0);
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        h h0 = this.a;
        if(h0 == null) {
            return this.a().read(b0);
        }
        i i0 = O.parse(b0);
        return !this.f || !i0.isJsonNull() ? h0.deserialize(i0, this.c.getType(), this.e) : null;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.a().write(c0, object0);
    }
}

