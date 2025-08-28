package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.u;
import com.google.gson.v;
import u6.a;

class ObjectTypeAdapter.1 implements v {
    public final u b;

    public ObjectTypeAdapter.1(u u0) {
        super();
        this.b = u0;
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        return a0.getRawType() == Object.class ? new ObjectTypeAdapter(d0, this.b) : null;
    }
}

