package com.squareup.moshi;

import e7.f;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class u0 extends C {
    public final h0 a;
    public final C b;
    public final C c;
    public final C d;
    public final C e;
    public final C f;

    public u0(h0 h00) {
        super();
        this.a = h00;
        this.b = h00.adapter(List.class);
        this.c = h00.adapter(Map.class);
        this.d = h00.adapter(String.class);
        this.e = h00.adapter(Double.class);
        this.f = h00.adapter(Boolean.class);
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        switch(j0.a[h0.peek().ordinal()]) {
            case 1: {
                return this.b.fromJson(h0);
            }
            case 2: {
                return this.c.fromJson(h0);
            }
            case 3: {
                return this.d.fromJson(h0);
            }
            case 4: {
                return this.e.fromJson(h0);
            }
            case 5: {
                return this.f.fromJson(h0);
            }
            case 6: {
                return h0.nextNull();
            }
            default: {
                throw new IllegalStateException("Expected a value but was " + h0.peek() + " at path " + h0.getPath());
            }
        }
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        Class class0 = object0.getClass();
        if(class0 == Object.class) {
            q0.beginObject();
            q0.endObject();
            return;
        }
        Class class1 = Map.class;
        if(class1.isAssignableFrom(class0)) {
            class0 = class1;
        }
        else {
            class1 = Collection.class;
            if(class1.isAssignableFrom(class0)) {
                class0 = class1;
            }
        }
        this.a.adapter(class0, f.NO_ANNOTATIONS).toJson(q0, object0);
    }

    @Override
    public String toString() {
        return "JsonAdapter(Object)";
    }
}

